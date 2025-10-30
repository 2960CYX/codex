package com.ruoyi.blog.service;

import java.util.List;
import com.ruoyi.blog.domain.BlogComment;

/**
 * 博客-评论Service接口
 * 
 * @author CYX
 * @date 2025-10-31
 */
public interface IBlogCommentService 
{
    /**
     * 查询博客-评论
     * 
     * @param commentId 博客-评论主键
     * @return 博客-评论
     */
    public BlogComment selectBlogCommentByCommentId(String commentId);

    /**
     * 查询博客-评论列表
     * 
     * @param blogComment 博客-评论
     * @return 博客-评论集合
     */
    public List<BlogComment> selectBlogCommentList(BlogComment blogComment);

    /**
     * 新增博客-评论
     * 
     * @param blogComment 博客-评论
     * @return 结果
     */
    public int insertBlogComment(BlogComment blogComment);

    /**
     * 修改博客-评论
     * 
     * @param blogComment 博客-评论
     * @return 结果
     */
    public int updateBlogComment(BlogComment blogComment);

    /**
     * 批量删除博客-评论
     * 
     * @param commentIds 需要删除的博客-评论主键集合
     * @return 结果
     */
    public int deleteBlogCommentByCommentIds(String[] commentIds);

    /**
     * 删除博客-评论信息
     * 
     * @param commentId 博客-评论主键
     * @return 结果
     */
    public int deleteBlogCommentByCommentId(String commentId);
}
