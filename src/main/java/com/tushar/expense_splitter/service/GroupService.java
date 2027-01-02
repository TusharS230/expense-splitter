package com.tushar.expense_splitter.service;

import com.tushar.expense_splitter.dto.GroupRequest;
import com.tushar.expense_splitter.exception.GroupNotFoundException;
import com.tushar.expense_splitter.model.Group;
import com.tushar.expense_splitter.model.User;
import com.tushar.expense_splitter.repository.GroupRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupService {

    private final GroupRepository groupRepository;
    private final UserService userService;

    public GroupService(GroupRepository groupRepository, UserService userService) {
        this.groupRepository = groupRepository;
        this.userService = userService;
    }

    public Group saveGroup(GroupRequest request) {
        Group group = new Group(null, request.name());
        return groupRepository.save(group);
    }

    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    public Group getGroupById(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new GroupNotFoundException(id));
    }

    public Group addMember(Long groupId, Long userId) {
            Group group = getGroupById(groupId);
            User user = userService.findUserById(userId);
            group.getMembers().add(user);
            return groupRepository.save(group);
    }

    public Group removeMember(Long groupId, Long userId) {
        Group group = getGroupById(groupId);
        User user = userService.findUserById(userId);
        group.getMembers().remove(user);
        return groupRepository.save(group);
    }
}
