package zametka.zametka.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import zametka.zametka.dto.NoteRequestDTO;
import zametka.zametka.dto.NoteResponseDTO;
import zametka.zametka.service.ZametkaService;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class ZametkaController {
    private final ZametkaService zametkaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NoteResponseDTO createNote(@RequestBody @Valid NoteRequestDTO noteRequestDTO) {
        return zametkaService.createNote(noteRequestDTO);
    }

    @GetMapping
    public List<NoteResponseDTO> getAllNotes() {
        return zametkaService.getAllNotes();
    }

    @GetMapping("/{id}")
    public NoteResponseDTO getNoteById(@PathVariable Long id) {
        return zametkaService.getNoteById(id);
    }

    @PutMapping("/{id}")
    public NoteResponseDTO updateNote(
            @PathVariable Long id,
            @RequestBody @Valid NoteRequestDTO noteRequestDTO) {
        return zametkaService.updateNote(id, noteRequestDTO);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNote(@PathVariable Long id) {
        zametkaService.deleteNote(id);
    }

    @GetMapping("/completed")
    public List<NoteResponseDTO> getCompletedNotes() {
        return zametkaService.getCompletedNotes();
    }

    @GetMapping("/active")
    public List<NoteResponseDTO> getActiveNotes() {
        return zametkaService.getActiveNotes();
    }

}
