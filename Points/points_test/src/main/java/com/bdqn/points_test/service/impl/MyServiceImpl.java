package com.bdqn.points_test.service.impl;

import com.bdqn.points_test.entity.ActivityLogsEntity;
import com.bdqn.points_test.entity.PointTransactionsEntity;
import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.mapper.MyMapper;
import com.bdqn.points_test.mapper.UsersMapper;
import com.bdqn.points_test.service.MyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.*;

/**
 * 我的Service实现接口
 * */
@Service
public class MyServiceImpl implements MyService {
    @Autowired
    MyMapper myMapper;

    @Override
    public void update(UsersEntity usersEntity) {
        myMapper.update(usersEntity);
    }

    @Override
    public List<ActivityLogsEntity> getRecentActivitiesByUserId(int user_id) {
        return myMapper.getRecentActivitiesByUserId(user_id);
    }
    @Value("${avatar.upload-dir}")
    private String uploadDir;

    @Value("${avatar.allowed-types}")
    private String allowedTypes;

    @Value("${avatar.max-width}")
    private int maxWidth;

    @Value("${avatar.max-height}")
    private int maxHeight;

    public MyServiceImpl(MyMapper myMapper) {
        this.myMapper = myMapper;
    }

    @Override
    public Map<String, Object> uploadAvatar(Long userId, MultipartFile file) {
        Map<String, Object> result = new HashMap<>();

        // 1. 验证用户是否存在
        if (myMapper.checkUserExists(userId) == 0) {
            result.put("success", false);
            result.put("message", "用户不存在");
            return result;
        }

        // 2. 验证文件类型
        if (!isFileTypeAllowed(file.getContentType())) {
            result.put("success", false);
            result.put("message", "只允许上传图片文件（JPG/PNG/GIF）");
            return result;
        }

        try {
            // 3. 验证图片尺寸
            BufferedImage image = ImageIO.read(file.getInputStream());
            if (image == null) {
                result.put("success", false);
                result.put("message", "上传的文件不是有效图片");
                return result;
            }

            if (image.getWidth() > maxWidth || image.getHeight() > maxHeight) {
                result.put("success", false);
                result.put("message", String.format("图片尺寸不能超过%sx%s像素", maxWidth, maxHeight));
                return result;
            }

            // 4. 创建上传目录（确保路径标准化）
            File dir = new File(uploadDir);
            if (!dir.exists()) {
                boolean created = dir.mkdirs();
                if (!created) {
                    result.put("success", false);
                    result.put("message", "无法创建上传目录");
                    return result;
                }
            }

            // 5. 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFilename = UUID.randomUUID().toString() + fileExtension;

            // 6. 保存文件（使用绝对路径）
            File dest = new File(dir.getAbsolutePath(), newFilename);
            file.transferTo(dest);

            // 7. 更新数据库（使用相对URL路径）
            String avatarUrl = "/uploads/avatars/" + newFilename;
            myMapper.updateAvatarUrl(userId, avatarUrl);

            // 8. 返回结果
            result.put("success", true);
            result.put("message", "头像上传成功");
            result.put("avatarUrl", avatarUrl);

        } catch (IOException e) {
            e.printStackTrace();
            result.put("success", false);
            result.put("message", "头像上传失败: " + e.getMessage());
        }

        return result;
    }


    @Override
    public UsersEntity getCurrentAvatar(Long userId) {
        return myMapper.getAvatarUrl(userId);
    }

    @Override
    public List<PointTransactionsEntity> getActivityById(Long userId) {
        return myMapper.getActivityById(userId);
    }


    private boolean isFileTypeAllowed(String contentType) {
        if (contentType == null) return false;
        String[] types = allowedTypes.split(",");
        for (String type : types) {
            if (type.trim().equalsIgnoreCase(contentType)) {
                return true;
            }
        }
        return false;
    }
}
