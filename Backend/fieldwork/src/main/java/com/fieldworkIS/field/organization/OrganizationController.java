package com.fieldworkIS.field.organization;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/organization/api")
public class OrganizationController {

    @Autowired
    private OrganizationService organizationService;

    @PostMapping("/addOrganization")
    public Organization addOrganization(@RequestBody Organization organization){
        return organizationService.addOrganization(organization);
    }

    @GetMapping("/organizations")
    public List<Organization> fetchOrganization(){
        return organizationService.fetchOrganization();
    }
}
