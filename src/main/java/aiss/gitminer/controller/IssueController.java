package aiss.gitminer.controller;

import aiss.gitminer.exception.NotFoundException;
import aiss.gitminer.model.Issue;
import aiss.gitminer.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gitminer/issues")
public class IssueController {

    @Autowired
    IssueRepository issueRepository;

    @GetMapping
    public List<Issue> findAll(
            @RequestParam(name = "state", required = false) String state,
            @RequestParam(name = "authorId", required = false) String authorId
    ) {
        if (state != null && authorId != null) {
            return issueRepository.findAllByStateAndAuthor(state, authorId);
        } else if (state != null) {
            return issueRepository.findAllByState(state);
        } else if (authorId != null) {
            return issueRepository.findAllByAuthor(authorId);
        } else {
            return issueRepository.findAll();
        }
    }

    @GetMapping("/{id}")
    public Issue findOne(@PathVariable String id) throws NotFoundException {
        if(!issueRepository.existsById(id)){
            throw new NotFoundException();
        }

        return issueRepository.findById(id).get();
    }

}
