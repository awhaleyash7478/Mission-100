package com.example.notepad.controller;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class Notes {
    private  int id;
    private  String  noteData;

}
