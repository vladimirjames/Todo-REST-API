package dev.vladi;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TodoApplication {

    public static void main(String[] args) {

        SpringApplication.run(TodoApplication.class,args);
    }

}

/*
SET LINESIZE 200;
SET PAGESIZE 50;
SET WRAP OFF;

COLUMN ID FORMAT 999999
COLUMN DESCRIPTION FORMAT A30
COLUMN TITLE FORMAT A30
COLUMN IS_COMPLETE FORMAT A15


SELECT * FROM TODO;
*/