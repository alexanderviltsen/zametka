package zametka.zametka.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import zametka.zametka.dto.NoteRequestDTO;
import zametka.zametka.dto.NoteResponseDTO;
import zametka.zametka.entity.Zametka;
import zametka.zametka.mapper.ZametkaMapper;
import zametka.zametka.repository.ZametkaRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ZametkaService {

    @Autowired
    private ZametkaRepository zametkaRepository;
    @Autowired
    private ZametkaMapper zametkaMapper;

    public NoteResponseDTO createNote(NoteRequestDTO noteRequestDTO) {
        Zametka zametka = zametkaMapper.toEntity(noteRequestDTO);

        Zametka savedZametka = zametkaRepository.save(zametka);

        return zametkaMapper.toResponseDTO(savedZametka);
    }

    public List<NoteResponseDTO> getAllNotes() {
        List<Zametka> allZametkas = zametkaRepository.findAll();

        return allZametkas.stream()
                .filter(zametka -> !zametka.isDeleted())
                .map(zametkaMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public NoteResponseDTO getNoteById(Long id) {
        Optional<Zametka> zametkaOptional = zametkaRepository.findById(id);

        if (zametkaOptional.isPresent()) {
            Zametka zametka = zametkaOptional.get();

            if (zametka.isDeleted()) {
                throw new RuntimeException("Заметка с ID " + id + " удалена");
            }

            return zametkaMapper.toResponseDTO(zametka);
        } else {
            throw new RuntimeException("Заметка с ID " + id + " не найдена");
        }
    }

    public NoteResponseDTO updateNote(Long id, NoteRequestDTO noteRequestDTO) {

        Optional<Zametka> zametkaOptional = zametkaRepository.findById(id);

        if (zametkaOptional.isPresent()) {
            Zametka zametka = zametkaOptional.get();


            if (zametka.isDeleted()) {
                throw new RuntimeException("Нельзя обновить удаленную заметку");
            }

            zametkaMapper.updateEntityFromDTO(noteRequestDTO, zametka);

            Zametka updatedZametka = zametkaRepository.save(zametka);

            return zametkaMapper.toResponseDTO(updatedZametka);
        } else {
            throw new RuntimeException("Заметка с ID " + id + " не найдена");
        }
    }

    public void deleteNote(Long id) {

        Optional<Zametka> zametkaOptional = zametkaRepository.findById(id);

        if (zametkaOptional.isPresent()) {
            Zametka zametka = zametkaOptional.get();

            zametka.setDeleted(true);

            zametkaRepository.save(zametka);
        } else {
            throw new RuntimeException("Заметка с ID " + id + " не найдена");
        }
    }

    public List<NoteResponseDTO> getCompletedNotes() {
        List<Zametka> allZametkas = zametkaRepository.findAll();

        return allZametkas.stream()
                .filter(zametka -> !zametka.isDeleted())
                .filter(Zametka::isCompleted)
                .map(zametkaMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public List<NoteResponseDTO> getActiveNotes() {
        List<Zametka> allZametkas = zametkaRepository.findAll();

        return allZametkas.stream()
                .filter(zametka -> !zametka.isDeleted())
                .filter(zametka -> !zametka.isCompleted())
                .map(zametkaMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

}
