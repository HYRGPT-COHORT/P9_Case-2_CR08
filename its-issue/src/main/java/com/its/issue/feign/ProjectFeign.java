package com.its.issue.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "project-service", url = "${project.service.url}")
public interface ProjectFeign {

  @GetMapping("/projects/{projectId}")
  Object getProjectById(@PathVariable("projectId") int projectId);
}