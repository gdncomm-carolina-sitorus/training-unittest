package com.gdn.training;

import com.gdn.training.dummy.entity.Member;
import com.gdn.training.dummy.repository.MemberRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Member Service Test")
class MemberServiceTest {

  @InjectMocks
  private MemberService memberService;

  @Mock
  private MemberRepository memberRepository;

  @Test
  void suspendMemberWithSuccessfullySuspends() {
    when(memberRepository.getMember("member-id")).thenReturn(Member.builder()
        .id("member-id")
        .name("name")
        .suspended(false)
        .build());
    memberService.suspendMember("member-id");
    ArgumentCaptor<Member> captor = ArgumentCaptor.forClass(Member.class);
    verify(memberRepository).save(captor.capture());
    Member saved = captor.getValue();
    assertTrue(saved.isSuspended());
  }

  @Test
  void suspendMemberWithMemberNotFoundShouldThrow() {
    when(memberRepository.getMember("notfound")).thenReturn(null);
    RuntimeException ex =
        assertThrows(RuntimeException.class, () -> memberService.suspendMember("notfound"));
    assertEquals("Member not found", ex.getMessage());
  }

  @Test
  void suspendMemberWithAlreadySuspendedShouldThrow() {
    Member member = new Member();
    member.setSuspended(true);
    when(memberRepository.getMember("999")).thenReturn(member);
    RuntimeException ex =
        assertThrows(RuntimeException.class, () -> memberService.suspendMember("999"));
    assertEquals("Member already suspended", ex.getMessage());
    verify(memberRepository, never()).save(any());
  }
}