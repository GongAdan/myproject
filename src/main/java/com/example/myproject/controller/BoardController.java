package com.example.myproject.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.myproject.dto.BoardDTO;
import com.example.myproject.service.BoardService;

import lombok.RequiredArgsConstructor;

// Presentation Layer(표현 계층) : 클라이언트의 요청/응답을 처리
@Controller 
@RequiredArgsConstructor
@RequestMapping("/board") // localhost:9090/board
public class BoardController {
    
    // BoardService 빈 객체 주입
    private final BoardService boardService;

    // 게시글 목록 페이지(데이터 + html)
    @GetMapping("/list")
    public void listBoards(
        @PageableDefault(
            size = 5,
            sort = "boardId",
            direction = Sort.Direction.DESC
        ) Pageable pageable,
        Model model
    ) {
        // @PageableDefault() :
        // Pageable에 들어갈 값에 대해 default로 설정하는 기능
        // Pageable에 page 변수가 적용되어 있기 때문에
        // parameter로 전송된 "page"의 값이 Pageable 객체에 적용
        // 적용되는 요청 파라미터 : page, size, sort

        Page<BoardDTO> boards = boardService.getBoards(pageable);
        model.addAttribute("boards", boards);
    }

    // 게시글 등록 페이지
    @GetMapping("/register")
    public void registerForm() {

    }

    // 게시글 등록 처리
    @PostMapping("/register")
    public String registerBoard(@ModelAttribute BoardDTO boardDTO) {
        // @ModelAttribute : form data, request parameter로 전송된
        //      데이터를 객체에 바인딩 해주는 역할

        boardService.saveBoard(boardDTO);
        return "redirect:/board/list";
    }

    // 게시글 상세 페이지
    @GetMapping("/detail")
    public void detailBoard(Long boardId, Model model) {
        BoardDTO board = boardService.getBoardById(boardId);
        model.addAttribute("board", board);
    }

    // 게시글 수정 페이지
    @GetMapping("/edit")
    public void editForm(Long boardId, Model model) {
        BoardDTO board = boardService.getBoardById(boardId);
        model.addAttribute("board", board);
    }

    // 게시글 수정 처리 
    @PostMapping("/edit")
    public String editBoard(Long boardId, 
        BoardDTO boardDTO
    ) {

        boardService.updateBoard(boardId, boardDTO);

        return "redirect:/board/detail?boardId=" + boardId;
    }

    // 게시글 삭제 처리 
    @PostMapping("/delete")
    public String deleteBoard(Long boardId) {
        boardService.deleteBoard(boardId);
        return "redirect:/board/list";
    }

}
