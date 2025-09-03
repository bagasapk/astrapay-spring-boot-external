package com.astrapay.controller;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.astrapay.dto.BaseResponse;
import com.astrapay.dto.CreateNotesDtoRequest;
import com.astrapay.dto.NotesDto;
import com.astrapay.service.NotesService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(value = "/api/notes")
@Api(value = "NotesController")
@Slf4j
@CrossOrigin(origins = "http://localhost:4200")
public class NotesController {
    private final NotesService notesService;

    public NotesController(NotesService notesService) {
        this.notesService = notesService;
    }

    @GetMapping()
    @ApiOperation(value = "Get All Notes")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = NotesDto.class)
    })
    public ResponseEntity<BaseResponse<Object>> get() {
        try {
            return ResponseEntity.ok(new BaseResponse<>(HttpStatus.OK, "Success", notesService.findAll()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>(HttpStatus.BAD_REQUEST, "Failed", null));
        }
    }

    @GetMapping("/{noteId}")
    public ResponseEntity<BaseResponse<Object>> getById(@PathVariable Integer noteId) {
        try {
            return ResponseEntity.ok(new BaseResponse<>(HttpStatus.OK, "Success", notesService.findById(noteId)));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>(HttpStatus.BAD_REQUEST, "Failed", null));

        }
    }

    @PostMapping()
    public ResponseEntity<BaseResponse<Object>> post(@RequestBody @Valid CreateNotesDtoRequest request) {
        try {
            return new ResponseEntity<BaseResponse<Object>>(
                    new BaseResponse<Object>(HttpStatus.CREATED, "Sucess", notesService.create(request)),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>(HttpStatus.BAD_REQUEST, "Failed", null));
        }
    }

    @PutMapping("/{noteId}")
    public ResponseEntity<BaseResponse<Object>> put(@PathVariable Integer noteId,
            @RequestBody @Valid CreateNotesDtoRequest request) {
        try {
            return new ResponseEntity<BaseResponse<Object>>(
                    new BaseResponse<Object>(HttpStatus.OK, "Sucess",
                            notesService.update(new NotesDto(noteId, request.getTitle(), request.getContent()))),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>(HttpStatus.BAD_REQUEST, "Failed", null));
        }
    }

    @DeleteMapping("/{noteId}")
    public ResponseEntity<BaseResponse<Object>> delete(@PathVariable Integer noteId) {
        try {
            notesService.delete(noteId);
            return new ResponseEntity<BaseResponse<Object>>(
                    new BaseResponse<Object>(HttpStatus.OK, "Sucess",
                            null),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BaseResponse<>(HttpStatus.BAD_REQUEST, "Failed", null));
        }
    }

}