# Chức năng Ranking - SlitherQuest

## Mô tả
Chức năng Ranking cho phép người chơi xem bảng xếp hạng các người chơi đã đạt được điểm số cao nhất trong game.

## Cách sử dụng

### 1. Truy cập Ranking
- Mở game SlitherQuest
- Trong màn hình chính (GameJFrame), nhấn nút "Ranking" (có icon btnRanking.png)
- RankingFrame sẽ mở ra hiển thị bảng xếp hạng

### 2. Giao diện RankingFrame
- **Tiêu đề**: "🏆 TOP PLAYERS RANKING 🏆"
- **Bảng xếp hạng** hiển thị:
  - Rank: Hạng với emoji (🥇🥈🥉🏅)
  - Player Name: Tên người chơi
  - Score: Điểm số (với "pts")
  - Level: Mức độ (với "Level")
- **Nút Refresh**: Cập nhật lại dữ liệu từ file scores.txt
- **Nút Back to Menu**: Quay lại màn hình chính

### 3. Định dạng dữ liệu
File `scores.txt` hỗ trợ 2 định dạng:
- **Định dạng mới**: `Player Name, Score: 250, Level: 8`
- **Định dạng cũ**: `playerName|score|level`

### 4. Tính năng
- Tự động sắp xếp theo điểm số từ cao đến thấp
- Hiển thị emoji cho 3 hạng đầu
- Có thể refresh để cập nhật dữ liệu mới
- Giao diện đẹp với màu sắc và font chữ

## Cấu trúc code

### GameJFrame.java
- Thêm method `btnRankingActionPerformed()` để mở RankingFrame
- Kết nối nút btnRanking với RankingFrame

### RankingFrame.java
- Class chính để hiển thị bảng xếp hạng
- Method `loadScores()`: Đọc dữ liệu từ file scores.txt
- Method `parseScoreLine()`: Parse dữ liệu từ các định dạng khác nhau
- Class `PlayerScore`: Lưu trữ thông tin người chơi

## Test
Chạy file `TestRanking.java` để test chức năng:
```bash
javac TestRanking.java
java TestRanking
```

## Lưu ý
- File scores.txt phải tồn tại trong thư mục gốc của project
- Dữ liệu được sắp xếp tự động theo điểm số
- Có thể có nhiều người chơi cùng tên với điểm số khác nhau 