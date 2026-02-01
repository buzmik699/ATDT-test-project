package buzmakov.service;

import buzmakov.dto.ProfileDto;
import buzmakov.dto.StudentDto;
import buzmakov.exception.ResourceNotFoundException;
import buzmakov.mapper.ProfileMapper;
import buzmakov.mapper.StudentMapper;
import buzmakov.model.Profile;
import buzmakov.model.Student;
import buzmakov.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Сервис для работы со студентами.
@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true)
public class StudentService {

    StudentRepository studentRepository;
    StudentMapper studentMapper;
    ProfileMapper profileMapper;

    public List<StudentDto> getAll() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toDto)
                .toList();
    }

    public StudentDto getById(final Integer id) {
        val student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Студент с id %s не найден.".formatted(id)));
        return studentMapper.toDto(student);
    }

    public StudentDto getByEmail(final String email) {
        val student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Студент с email %s не найден.".formatted(email)));
        return studentMapper.toDto(student);
    }

    @Transactional
    public StudentDto create(final StudentDto dto) {
        if (studentRepository.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("Студент с email %s уже существует.".formatted(dto.email()));
        }
        val student = studentMapper.toEntity(dto);
        if (dto.profile() != null) {
            val profile = profileMapper.toEntity(dto.profile());
            profile.setStudent(student);
            student.setProfile(profile);
        }
        val saved = studentRepository.save(student);
        return studentMapper.toDto(saved);
    }

    @Transactional
    public StudentDto updateById(final Integer id, final StudentDto dto) {
        val student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Студент с id %s не найден.".formatted(id)));
        return updateStudent(dto, student);
    }

    @Transactional
    public StudentDto updateByEmail(final String email, final StudentDto dto) {
        val student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Студент с email %s не найден.".formatted(email)));
        return updateStudent(dto, student);
    }

    @Transactional
    public void deleteById(final Integer id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Студент с id %s не найден.".formatted(id));
        }
        studentRepository.deleteById(id);
    }

    @Transactional
    public void deleteByEmail(final String email) {
        val student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Студент с email %s не найден.".formatted(email)));
        studentRepository.delete(student);
    }

    private StudentDto updateStudent(final StudentDto dto, final Student student) {
        student.setName(dto.name());
        student.setEmail(dto.email());
        val profileDto = dto.profile();
        if (profileDto != null) {
            val profile = student.getProfile();
            if (profile == null) {
                val newProfile = profileMapper.toEntity(profileDto);
                newProfile.setStudent(student);
                student.setProfile(newProfile);
            } else {
                profile.setCity(profileDto.city());
                profile.setPhone(profileDto.phone());
            }
        } else {
            student.setProfile(null);
        }
        val saved = studentRepository.save(student);
        return studentMapper.toDto(saved);
    }
}
