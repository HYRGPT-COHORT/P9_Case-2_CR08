package com.its.userdetails.feign;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.its.userdetails.dto.IssueDTO;

@FeignClient(name = "issue-service", url = "${issue.service.url}")
public interface IssueFeign {

  @GetMapping("/issues/assignee/{userId}")
  List<IssueDTO> getIssuesByAssignee(@PathVariable("userId") int userId);
}