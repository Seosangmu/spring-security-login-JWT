package myweb.ssm.member.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import myweb.ssm.member.domain.Member;
import myweb.ssm.member.dto.MemberDTO;
import myweb.ssm.member.service.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;
import java.util.Objects;

@Controller
@RequestMapping("/member")
@Slf4j
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/signup")
    public String signupForm(@ModelAttribute MemberDTO memberDTO) {
        return "members/addMemberForm";
    }

    @PostMapping("/signup")
    public String doSignup(@Valid @ModelAttribute MemberDTO memberDTO, BindingResult result, RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("memberDTO", memberDTO);
            return "members/addMemberForm";
        }

        Member member = memberService.write(memberDTO);
        redirectAttributes.addFlashAttribute("userId", member.getUserId());

        return "redirect:/member/wellcome";
    }

    @GetMapping("/wellcome")
    public String showSignWellcome() {
        return "members/wellcome/signWellcomePage";
    }

    @GetMapping("/chkDuplicateId")
    public ResponseEntity<Map<String, Object>> chkDuplicateId(@RequestParam String userId) {
        Boolean exists = memberService.existsByUsername(userId);

        if (exists) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of(
                            "available", false,
                            "message", "이미 사용 중인 아이디입니다."
                    ));
        }

        return ResponseEntity.ok(
               Map.of(
                        "available", true,
                        "message", "사용 가능한 아이디 입니다."
                )
        );

    }
}
