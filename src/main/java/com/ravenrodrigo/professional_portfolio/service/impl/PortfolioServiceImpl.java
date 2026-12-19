/*
 * Copyright 2026-present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.ravenrodrigo.professional_portfolio.service.impl;

import com.ravenrodrigo.professional_portfolio.data.entity.Project;
import com.ravenrodrigo.professional_portfolio.service.IPortfolioService;
import com.ravenrodrigo.professional_portfolio.web.dto.ProjectCreateRequest;
import org.springframework.stereotype.Service;

/**
 * An implementation class for
 * the interface IPortfolioService.
 *
 * @author Raven Rodrigo
 */
@Service
public class PortfolioServiceImpl implements IPortfolioService {


    /**
     * A method that translate the project create request
     * in web to database.
     *
     * @param projectCreateRequest - Project Create POST request.
     * @return projectEntity
     */
    @Override
    public Project translateProjectCreateRequestToDb(ProjectCreateRequest projectCreateRequest) {

        Project project = new Project();

        project.setName(projectCreateRequest.name());
        project.setBrief(projectCreateRequest.summary());
        project.setSummary(projectCreateRequest.brief());
        project.setSummary(projectCreateRequest.live());
        project.setRepository(projectCreateRequest.repository());

        return project;
    }
}
