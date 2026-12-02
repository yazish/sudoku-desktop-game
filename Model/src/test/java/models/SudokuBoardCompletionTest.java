package models;

import org.junit.jupiter.api.Test;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SudokuBoardCompletionTest {

    @Test
    void checkEndGameRequiresTheFinalCell() {
        int[][] almostSolved = {
                {3, 2, 7, 6, 5, 1, 4, 8, 9},
                {5, 6, 9, 8, 7, 4, 3, 1, 2},
                {1, 4, 8, 2, 3, 9, 6, 7, 5},
                {7, 3, 6, 5, 4, 2, 8, 9, 1},
                {2, 5, 4, 1, 9, 8, 7, 6, 3},
                {9, 8, 1, 3, 6, 7, 2, 5, 4},
                {8, 9, 2, 4, 1, 6, 5, 3, 7},
                {6, 7, 3, 9, 2, 5, 1, 4, 8},
                {4, 1, 5, 7, 8, 3, 9, 2, 0}
        };
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        for (int row = 0; row < almostSolved.length; row++) {
            for (int column = 0; column < almostSolved[row].length; column++) {
                board.setField(column, row, almostSolved[row][column]);
            }
        }

        assertTrue(board.isValidSudoku(), "The filled cells follow Sudoku rules");
        assertFalse(board.checkEndGame(), "One blank cell keeps the game in progress");

        board.setField(8, 8, 6);

        assertTrue(board.checkEndGame(), "Filling the last cell correctly completes the game");
    }
}
