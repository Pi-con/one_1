const express = require('express');
const multer = require('multer');
const path = require('path');

const app = express();
const upload = multer({ dest: 'uploads/' });

app.post('/upload', upload.array('files'), (req, res) => {
    // req.files 是上传的文件数组
    // req.body 将包含文本字段，如果有的话

    const fileInfo = req.files.map(file => ({
        originalName: file.originalname,
        filename: file.filename,
        size: file.size,
        mimetype: file.mimetype
    }));

    res.json({
        success: true,
        message: '文件上传成功',
        files: fileInfo
    });
});

app.listen(3000, () => {
    console.log('服务器运行在 http://localhost:3000');
});