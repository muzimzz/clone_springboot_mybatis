package clone.board.mybatis.controller;

import clone.board.mybatis.dto.BoardDto;
import clone.board.mybatis.service.BoardService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

    private final BoardService boardService;

    public HomeController(BoardService boardService) {
        this.boardService = boardService;
    }

    @GetMapping("/")
    public String home() {
        System.out.println("HomeController.home()");
        return "index";
    }

    @GetMapping("/save")
    public String save() {
        System.out.println("HomeController.save()");
        return "save";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute BoardDto boardDto) {
        boardService.save(boardDto);
        return "index";
    }

}
