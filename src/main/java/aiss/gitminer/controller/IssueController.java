package aiss.gitminer.controller;

import aiss.gitminer.exception.NotFoundException;
import aiss.gitminer.model.Comment;
import aiss.gitminer.model.Issue;
import aiss.gitminer.repository.CommentRepository;
import aiss.gitminer.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gitminer/issues")
public class IssueController {

    @Autowired
    IssueRepository issueRepository;

    @Autowired
    CommentRepository commentRepository;

    @GetMapping
    public List<Issue> findAll(
            @RequestParam(name = "state", required = false) String state,
            @RequestParam(name = "authorId", required = false) String authorId
    ) {
        return issueRepository.findAllByStateAndAuthor(state, authorId);
    }

    @GetMapping("/{id}")
    public Issue findOne(@PathVariable String id) throws NotFoundException {
        if(!issueRepository.existsById(id)){
            throw new NotFoundException();
        }

        return issueRepository.findById(id).get();
    }

    @GetMapping("/{id}/comments")
    public List<Comment> findAll(@PathVariable String id) throws NotFoundException {
        if(!issueRepository.existsById(id)){
            throw new NotFoundException();
        }

        return issueRepository.findById(id).get().getComments();
    }

}
