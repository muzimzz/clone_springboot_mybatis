package clone.board.mybatis.service;

import clone.board.mybatis.dto.BoardDTO;
import clone.board.mybatis.dto.BoardFileDTO;
import clone.board.mybatis.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardRepository boardRepository;

    public void save(BoardDTO boardDTO) throws IOException {

        if (boardDTO.getBoardFileList().get(0).isEmpty()) {
            boardDTO.setFileAttached(0);
            BoardDTO savedBoard = boardRepository.save(boardDTO);
        } else {
            boardDTO.setFileAttached(1);
            BoardDTO savedBoard = boardRepository.save(boardDTO);

            List<MultipartFile> boardFiles = boardDTO.getBoardFileList();
            for (MultipartFile boardFile : boardFiles) {
                String originalFileName = boardFile.getOriginalFilename();
                String storedFileName = System.currentTimeMillis() + "-" + originalFileName;

                BoardFileDTO boardFileDTO = new BoardFileDTO();
                boardFileDTO.setOriginalFileName(originalFileName);
                boardFileDTO.setStoredFileName(storedFileName);
                boardFileDTO.setBoardId(savedBoard.getId());

                String savePath = "D:\\URECA/clone_springboot_mybatis_uploaded_files/" + storedFileName;
                boardFile.transferTo(new File(savePath));
                boardRepository.fileSave(boardFileDTO);
            }
        }
    }

    public List<BoardDTO> findAll() {
        return boardRepository.findAll();
    }

    public void updateHits(Long id) {
        boardRepository.updateHits(id);
    }

    public BoardDTO findById(Long id) {
        return boardRepository.findById(id);
    }

    public void update(BoardDTO boardDTO) {
        boardRepository.update(boardDTO);
    }

    public boolean validBoardPassword(String originBoardPass, String BoardPass) {
        return originBoardPass.equals(BoardPass);
    }

    public void delete(Long id) {
        boardRepository.delete(id);
    }

    public List<BoardFileDTO> findFile(Long id) {
        return boardRepository.findFile(id);
    }
}
