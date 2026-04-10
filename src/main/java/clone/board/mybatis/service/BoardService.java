package clone.board.mybatis.service;

import clone.board.mybatis.dto.BoardDto;
import clone.board.mybatis.repository.BoardRepository;
import org.springframework.stereotype.Service;

@Service
public class BoardService {

    private final BoardRepository boardRepository;

    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    public void save(BoardDto boardDto) {
        boardRepository.save(boardDto);
    }
}
