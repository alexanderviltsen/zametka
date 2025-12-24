package zametka.zametka.mapper;

import org.springframework.stereotype.Component;
import zametka.zametka.dto.NoteRequestDTO;
import zametka.zametka.dto.NoteResponseDTO;
import zametka.zametka.entity.Zametka;

@Component
public class ZametkaMapper {
    public Zametka toEntity(NoteRequestDTO dto) {
        Zametka zametka = new Zametka();
        zametka.setTitle(dto.getTitle());
        zametka.setDescription(dto.getDescription());
        zametka.setCompleted(dto.isCompleted());
        zametka.setDeleted(false);
        return zametka;
    }

    public NoteResponseDTO toResponseDTO(Zametka zametka) {
        NoteResponseDTO dto = new NoteResponseDTO();
        dto.setId(zametka.getId());
        dto.setTitle(zametka.getTitle());
        dto.setDescription(zametka.getDescription());
        dto.setCompleted(zametka.isCompleted());
        dto.setDeleted(zametka.isDeleted());
        dto.setCreatedAt(zametka.getCreatedAt());
        dto.setUpdatedAt(zametka.getUpdatedAt());
        return dto;
    }

    public void updateEntityFromDTO(NoteRequestDTO dto, Zametka zametka) {

        if (dto.getTitle() != null && !dto.getTitle().trim().isEmpty()) {
            zametka.setTitle(dto.getTitle());
        }
        if (dto.getDescription() != null && !dto.getDescription().trim().isEmpty()) {
            zametka.setDescription(dto.getDescription());
        }
        zametka.setCompleted(dto.isCompleted());
    }
}

