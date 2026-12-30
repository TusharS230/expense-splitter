package com.tushar.expense_splitter.service;

import com.tushar.expense_splitter.dto.GroupRequest;
import com.tushar.expense_splitter.exception.GroupNotFoundException;
import com.tushar.expense_splitter.model.Group;
import com.tushar.expense_splitter.repository.GroupRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupService {

    private final GroupRepository groupRepository;

    public GroupService(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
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
}
