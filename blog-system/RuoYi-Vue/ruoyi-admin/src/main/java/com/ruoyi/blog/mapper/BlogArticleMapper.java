package com.ruoyi.blog.mapper;

import java.util.List;
import com.ruoyi.blog.domain.BlogArticle;

/**
 * 博客-文章Mapper接口
 * 
 * @author CYX
 * @date 2025-10-31
 */
public interface BlogArticleMapper 
{
    /**
     * 查询博客-文章
     * 
     * @param articleId 博客-文章主键
     * @return 博客-文章
     */
    public BlogArticle selectBlogArticleByArticleId(String articleId);

    /**
     * 查询博客-文章列表
     * 
     * @param blogArticle 博客-文章
     * @return 博客-文章集合
     */
    public List<BlogArticle> selectBlogArticleList(BlogArticle blogArticle);

    /**
     * 新增博客-文章
     * 
     * @param blogArticle 博客-文章
     * @return 结果
     */
    public int insertBlogArticle(BlogArticle blogArticle);

    /**
     * 修改博客-文章
     * 
     * @param blogArticle 博客-文章
     * @return 结果
     */
    public int updateBlogArticle(BlogArticle blogArticle);

    /**
     * 删除博客-文章
     * 
     * @param articleId 博客-文章主键
     * @return 结果
     */
    public int deleteBlogArticleByArticleId(String articleId);

    /**
     * 批量删除博客-文章
     * 
     * @param articleIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBlogArticleByArticleIds(String[] articleIds);
}
