package org.example.apianalysis.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
public class DateController {
    Date date = new Date();

    @GetMapping("/date")
    public String date(@RequestParam(required = false) String onlyTime){
        date = new Date();
        if(onlyTime == null){
            return date.toString();
        }
        if(onlyTime.equals("yes")){
            return date.getTime() + "";
        }
        else{
           return date.toString();
        }
    }
}
