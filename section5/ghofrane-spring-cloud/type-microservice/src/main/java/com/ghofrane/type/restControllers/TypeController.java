package com.ghofrane.type.restControllers;


import com.ghofrane.type.dto.TypeDto;
import com.ghofrane.type.service.TypeService;
import lombok.AllArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/types")
@AllArgsConstructor
public class TypeController {

    private TypeService typeService;

    @GetMapping("{nom}")
    public ResponseEntity<TypeDto> getTypeByNom(@PathVariable("nom") String nom) {
        return new ResponseEntity<>(typeService.getTypeByNom(nom), HttpStatus.OK);
    }
}
