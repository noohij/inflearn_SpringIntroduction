package hello.hello_spring.service;

import hello.hello_spring.domain.Member;
import hello.hello_spring.repository.MemberRepository;
import hello.hello_spring.repository.MemoryMemberRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class MemberServiceTest {

  MemberService memberService;
  MemoryMemberRepository repository;

  @BeforeEach
  public void beforeEach(){
    MemberRepository memberRepository = new MemoryMemberRepository();
    MemberService memberService = new MemberService(memberRepository);
  }

  @AfterEach
  public void afterEach(){
    repository.clearStore();
  }

  @Test
  void 회원가입() {
    //given
    Member member = new Member();
    member.setName("hello");

    //when
    Long saveId = memberService.join(member);

    //then
    Member foundMember = memberService.findOne(saveId).get();
    assertThat(foundMember.getName()).isEqualTo(member.getName());
  }

  @Test
  public void 중복_회원_예외(){
    //given
    Member member1 = new Member();
    member1.setName("duplicatedName");

    //when
    Member member2 = new Member();
    member2.setName("duplicatedName");

    //then
    memberService.join(member1);
    assertThrows(IllegalStateException.class, () -> memberService.join(member2));
  }

  @Test
  void findMembers() {
  }

  @Test
  void findOne() {
  }
}