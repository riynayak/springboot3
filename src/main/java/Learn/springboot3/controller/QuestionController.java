package Learn.springboot3.controller;

import Learn.springboot3.model.ApiResponseDTO;
import Learn.springboot3.pojo.Question;
import Learn.springboot3.service.QuestionManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/v1/question")
public class QuestionController {
    @Autowired
    QuestionManagerService questionManagerService;

    @GetMapping("/list")
    public ResponseEntity<ApiResponseDTO<List<Question>>> listQuestions(){
        Optional<List<Question>> questionList = questionManagerService.getQuestions();

        if (questionList.isEmpty()){
            return ResponseEntity.ok(new ApiResponseDTO<>("No question found", null, HttpStatus.OK.value()));
        }
        return new ResponseEntity<>(new ApiResponseDTO<>(null,questionList.get() ,HttpStatus.OK.value()), HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getQuestion(@PathVariable String id){
        Question question = questionManagerService.getQuestionById(id);
        Map<String, Object> body = new HashMap<>();
        body.put("timeStamp", LocalDateTime.now());
        body.put("questions", question);
        return new ResponseEntity<>(body, HttpStatus.OK);

    }

    @PostMapping("")
    public ResponseEntity<ApiResponseDTO<Boolean>> createQuestion(@RequestBody Question question){
        questionManagerService.createQuestion(question);
        return ResponseEntity.ok(new ApiResponseDTO<>("Succesfully added", true, HttpStatus.OK.value()));

    }
}
