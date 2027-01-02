package com.tushar.expense_splitter.controller;

import com.tushar.expense_splitter.dto.GroupRequest;
import com.tushar.expense_splitter.model.Group;
import com.tushar.expense_splitter.service.GroupService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class GroupController {

    private final GroupService groupService;

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @PostMapping("/groups")
    public Group addGroup(@Valid @RequestBody GroupRequest request) {
        return groupService.saveGroup(request);
    }

    @GetMapping("/groups")
    public List<Group> getAllGroups() {
        return groupService.getAllGroups();
    }

    @GetMapping("/groups/{id}")
    public Group getGroupById(@PathVariable Long id) {
        return groupService.getGroupById(id);
    }

    @PostMapping("/groups/{groupId}/members/{userId}")
    public Group addMember(@PathVariable Long groupId, @PathVariable Long userId) {
        return groupService.addMember(groupId, userId);
    }

    @DeleteMapping("/groups/{groupId}/members/{userId}")
    public Group removeMember(@PathVariable Long groupId, @PathVariable Long userId) {
        return groupService.removeMember(groupId, userId);
    }
}
