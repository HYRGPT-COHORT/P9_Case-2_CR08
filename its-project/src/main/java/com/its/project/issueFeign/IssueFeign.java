package com.its.project.issueFeign;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.its.project.dto.IssueDTO;

@FeignClient(name = "issue-service", url = "${issue.service.url}")
public interface IssueFeign {

  @GetMapping("/issues/project/{projectId}")
  List<IssueDTO> getIssuesByProjectId(@PathVariable("projectId") int projectId);
}