package com.ruoyi.blog.service;

import java.util.List;
import com.ruoyi.blog.domain.BlogTag;

/**
 * 博客-标签Service接口
 * 
 * @author ruoyi
 * @date 2025-10-31
 */
public interface IBlogTagService 
{
    /**
     * 查询博客-标签
     * 
     * @param tagId 博客-标签主键
     * @return 博客-标签
     */
    public BlogTag selectBlogTagByTagId(String tagId);

    /**
     * 查询博客-标签列表
     * 
     * @param blogTag 博客-标签
     * @return 博客-标签集合
     */
    public List<BlogTag> selectBlogTagList(BlogTag blogTag);

    /**
     * 新增博客-标签
     * 
     * @param blogTag 博客-标签
     * @return 结果
     */
    public int insertBlogTag(BlogTag blogTag);

    /**
     * 修改博客-标签
     * 
     * @param blogTag 博客-标签
     * @return 结果
     */
    public int updateBlogTag(BlogTag blogTag);

    /**
     * 批量删除博客-标签
     * 
     * @param tagIds 需要删除的博客-标签主键集合
     * @return 结果
     */
    public int deleteBlogTagByTagIds(String[] tagIds);

    /**
     * 删除博客-标签信息
     * 
     * @param tagId 博客-标签主键
     * @return 结果
     */
    public int deleteBlogTagByTagId(String tagId);
}
