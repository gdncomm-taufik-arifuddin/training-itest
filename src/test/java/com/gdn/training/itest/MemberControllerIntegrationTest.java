package com.gdn.training.itest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gdn.training.itest.entity.Member;
import com.gdn.training.itest.repository.MemberRepository;
import com.gdn.training.itest.web.model.request.UpdateMemberNameRequest;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DataJpaTest
@AutoConfigureMockMvc
public class MemberControllerIntegrationTest {

  public WireMockServer wireMockServer = new WireMockServer(8181);

  @Autowired
  private MemberRepository memberRepository;

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @BeforeEach
  public void setUpMember(){
    memberRepository.save(Member.builder()
            .id("member-1")
            .name("new-member")
        .build());
  }

  @Test
  public void getMember() throws Exception {
    String contentAsString = mockMvc.perform(get("/member/member-1"))
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andReturn().getResponse().getContentAsString();

    Member member = objectMapper.readValue(contentAsString, Member.class);
    assertEquals("member-1", member.getId());
    assertEquals("new-member", member.getName());
  }

  @Test
  public void getMemberNotFound() throws Exception {
    mockMvc.perform(get("/member/member-2"))
        .andExpect(MockMvcResultMatchers.status().isNotFound())
        .andReturn().getResponse().getContentAsString();
  }

  @Test
  public void uptedeMember() throws Exception {
    String contentAsString = mockMvc.perform(put("/member/member-1/_update")
            .header("Content-Type", "application/json")
            .content(objectMapper.writeValueAsString(UpdateMemberNameRequest.builder()
                    .name("update-member")
                .build())))
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andReturn().getResponse().getContentAsString();

    Member member = objectMapper.readValue(contentAsString, Member.class);
    assertEquals("member-1", member.getId());
    assertEquals("update-member", member.getName());
  }

  @SneakyThrows
  @Test
  public void testWireMock(){
    wireMockServer.start();

    wireMockServer.stubFor(WireMock.get(WireMock.urlEqualTo("/dummy/member"))
        .willReturn(WireMock.aResponse()
            .withHeader("Content-Type", "application/json")
            .withBody("{\"id\":\"dummy1\",\"name\":\"dummy-member\"}")
            .withStatus(HttpStatus.OK.value())));


    given()
        .port(8181)
        .get("/dummy/member")
        .then()
        .statusCode(HttpStatus.OK.value())
        .body("id", equalTo("dummy1"))
        .body("name", equalTo("dummy-member"));


    wireMockServer.stop();
  }

}
