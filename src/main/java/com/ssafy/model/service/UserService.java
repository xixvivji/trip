package com.ssafy.model.service;

import com.ssafy.model.dao.UserDao;
import com.ssafy.model.dto.User;
import java.util.Optional;
import java.util.List;

public class UserService {
    private UserDao userDao = new UserDao();

    // 회원가입
    public boolean signup(User user) {
        // 중복 체크: username, email
        if (userDao.existsByUsername(user.getUsername()) || userDao.existsByEmail(user.getEmail())) {
            return false;
        }
        userDao.save(user);
        return true;
    }

    // 로그인
    public Optional<User> login(String username, String password) {
        Optional<User> userOpt = userDao.findByUsername(username);
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            return userOpt;
        }
        return Optional.empty();
    }

    // 이메일로 조회
    public Optional<User> findByEmail(String email) {
        return userDao.findByEmail(email);
    }

    // 아이디로 조회
    public Optional<User> findByUsername(String username) {
        return userDao.findByUsername(username);
    }

    // 아이디로 조회 (Optional 없이)
    public User getUserByUsername(String username) {
        Optional<User> userOpt = userDao.findByUsername(username);
        return userOpt.orElse(null);
    }

    // 회원정보 수정
    public boolean updateUser(User user, String name, String phone, String password, String email) {
        User dbUser = getUserByUsername(user.getUsername());
        if (dbUser == null) return false;

        // 이메일을 변경하는 경우, 중복 체크
        if (!dbUser.getEmail().equals(email) && userDao.existsByEmail(email)) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }

        dbUser.setName(name);
        dbUser.setPhone(phone);
        if (password != null && !password.isEmpty()) dbUser.setPassword(password);
        dbUser.setEmail(email);

        // DB update 쿼리 호출 (아래 메서드는 UserDao에 따로 구현 필요!)
        userDao.updateUser(dbUser);
        return true;
    }

    // 전체 회원 목록
    public List<User> getAllUsers() {
        return userDao.findAllUsers();
    }
    // 회원삭제
    public boolean deleteUser(String username) {
        return userDao.deleteUser(username);
    }
    
    public void updatePassword(long userId, String newPassword) {
        userDao.updatePassword(userId, newPassword);
    }
}