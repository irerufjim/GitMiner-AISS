package aiss.gitminer.controller;

import aiss.gitminer.exception.NotFoundException;
import aiss.gitminer.model.Comment;
import aiss.gitminer.model.Issue;
import aiss.gitminer.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@ResponseStatus
public class IssueController {

    @Autowired
    IssueRepository issueRepository;

    @GetMapping
    public List<Issue> findAll(@RequestParam String status){
        return issueRepository.findAll();
    }

    @GetMapping("/{id}")
    public Issue findOne(@PathVariable String id) throws NotFoundException {
        if(!issueRepository.existsById(id)){
            throw new NotFoundException();
        }
        Optional<Issue> issue = issueRepository.findById(id);
        return issueRepository.findById(id).get();
    }

}
