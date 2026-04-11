package clone.board.mybatis.controller;

import clone.board.mybatis.dto.BoardDTO;
import clone.board.mybatis.dto.BoardFileDTO;
import clone.board.mybatis.repository.BoardRepository;
import clone.board.mybatis.service.BoardService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @GetMapping("/save")
    public String save() {
        return "save";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute BoardDTO boardDto) throws IOException {
        boardService.save(boardDto);
        return "index";
    }

    @GetMapping("/list")
    public String findAll(Model model) {
        List<BoardDTO> boardDTOList = boardService.findAll();
        model.addAttribute("boardList", boardDTOList);
        return "list";
    }

    @GetMapping("/{id}")
    public String findById(@PathVariable("id") Long id, Model model) {
        // 조회수 +1
        boardService.updateHits(id);
        BoardDTO boardDTO = boardService.findById(id);
        // 상세 내용 표시
        model.addAttribute("board", boardDTO);

        if (boardDTO.getFileAttached() == 1) {
            List<BoardFileDTO> boardFileList = boardService.findFile(id);
            model.addAttribute("boardFileList", boardFileList);
        }
        return "detail";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable("id") Long id, Model model) {
        model.addAttribute("board", boardService.findById(id));
        return "update";
    }

    @PostMapping("/update/{id}")
    public String update(@ModelAttribute BoardDTO boardDTO, Model model, HttpServletResponse response) throws IOException {
        String originBoardPass = boardService.findById(boardDTO.getId()).getBoardPass();

        if (boardService.validBoardPassword(originBoardPass, boardDTO.getBoardPass())) {
            boardService.update(boardDTO);
            BoardDTO updatedDTO = boardService.findById(boardDTO.getId());
            model.addAttribute("board", updatedDTO);

            return "detail";
        } else {
            response.setContentType("text/html; charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.println("<script>alert('비밀번호가 틀렸습니다!'); history.back();</script>");
            out.flush();
            out.close();

            return null;
        }
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        boardService.delete(id);
        return "redirect:/list";

    }


}
