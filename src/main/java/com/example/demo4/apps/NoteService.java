package com.example.demo4.apps;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo4.apps.dto.NoteRequestDto;
import com.example.demo4.apps.dto.NoteResponseDto;
import com.example.demo4.apps.dto.NoteUpdateRequestDto;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class NoteService {
    private final NoteRepo noteRepo;
    private final NoteMapper noteMapper;

    public NoteResponseDto createNote(NoteRequestDto dto) {
        Note note = noteMapper.toEntity(dto);
        Note savedNote = noteRepo.saveAndFlush(note);
        return noteMapper.toDto(savedNote);
    }

    public List<NoteResponseDto> getAllNotes() {
        List<Note> notes = noteRepo.findAll();
        return noteMapper.toDtos(notes);
    }

    public NoteResponseDto getNote(UUID id) {
        Note note = noteRepo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        return noteMapper.toDto(note);
    }

    public NoteResponseDto updateNote(UUID id, NoteUpdateRequestDto dto) {
        Note note = noteRepo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        noteMapper.toEntityFromDto(dto, note);
        return noteMapper.toDto(note);
    }

    public void deleteNote(UUID id) {
        noteRepo.deleteById(id);
    }
}
