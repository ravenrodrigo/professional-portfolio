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
package com.ravenrodrigo.professional_portfolio.service;

import com.ravenrodrigo.professional_portfolio.data.entity.Project;
import com.ravenrodrigo.professional_portfolio.data.repository.ProjectRepository;
import com.ravenrodrigo.professional_portfolio.service.impl.PortfolioServiceImpl;
import com.ravenrodrigo.professional_portfolio.web.dto.ProjectCreateRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * @author Raven Rodrigo
 */
@ExtendWith(MockitoExtension.class)
@SpringBootTest
public class ProjectServiceUnitTest {

    @InjectMocks
    PortfolioServiceImpl portfolioServiceImpl;

    @Mock
    ProjectRepository projectRepository;

    @Test
    @DisplayName("It should translate the project create request from web to db.")
    void shouldTranslateTheProjectCreateRequestToDb() {
        // Arrange
        ProjectCreateRequest firstProject = new ProjectCreateRequest(
                new byte[]{1 ,2, 3,},
                "First Project",
                "The first project.",
                "Brief explanation of first project.",
                "www.firstproject.com",
                "www.github.com/firstproject"
        );

        Project expectedProject = new Project(
                new byte[]{1 ,2, 3,},
                "First Project",
                "The first project.",
                "Brief explanation of first project.",
                "www.firstproject.com",
                "www.github.com/firstproject"
        );

        // Act
        Project actualProject = portfolioServiceImpl.translateProjectCreateRequestToDb(firstProject);

        // Assert
        assertNotNull(actualProject);
        assertEquals(expectedProject.getName(), actualProject.getName());
    }
}
