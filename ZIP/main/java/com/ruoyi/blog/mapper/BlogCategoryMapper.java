package com.ruoyi.blog.mapper;

import java.util.List;
import com.ruoyi.blog.domain.BlogCategory;

/**
 * 博客-分类Mapper接口
 * 
 * @author CYX
 * @date 2025-10-31
 */
public interface BlogCategoryMapper 
{
    /**
     * 查询博客-分类
     * 
     * @param categoryId 博客-分类主键
     * @return 博客-分类
     */
    public BlogCategory selectBlogCategoryByCategoryId(String categoryId);

    /**
     * 查询博客-分类列表
     * 
     * @param blogCategory 博客-分类
     * @return 博客-分类集合
     */
    public List<BlogCategory> selectBlogCategoryList(BlogCategory blogCategory);

    /**
     * 新增博客-分类
     * 
     * @param blogCategory 博客-分类
     * @return 结果
     */
    public int insertBlogCategory(BlogCategory blogCategory);

    /**
     * 修改博客-分类
     * 
     * @param blogCategory 博客-分类
     * @return 结果
     */
    public int updateBlogCategory(BlogCategory blogCategory);

    /**
     * 删除博客-分类
     * 
     * @param categoryId 博客-分类主键
     * @return 结果
     */
    public int deleteBlogCategoryByCategoryId(String categoryId);

    /**
     * 批量删除博客-分类
     * 
     * @param categoryIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBlogCategoryByCategoryIds(String[] categoryIds);
}
