package com.ruoyi.blog.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 博客-文章对象 blog_article
 * 
 * @author CYX
 * @date 2025-10-31
 */
public class BlogArticle extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 文章ID */
    private String articleId;

    /** 作者ID (关联sys_user，应用层校验) */
    @Excel(name = "作者ID (关联sys_user，应用层校验)")
    private String userId;

    /** 分类ID (关联blog_category，应用层校验) */
    @Excel(name = "分类ID (关联blog_category，应用层校验)")
    private String categoryId;

    /** 文章标题 */
    @Excel(name = "文章标题")
    private String title;

    /** URL别名（唯一） */
    @Excel(name = "URL别名", readConverterExp = "唯=一")
    private String slug;

    /** 文章摘要 */
    @Excel(name = "文章摘要")
    private String summary;

    /** 封面图URL */
    @Excel(name = "封面图URL")
    private String coverImage;

    /** 封面图替代文本(SEO) */
    @Excel(name = "封面图替代文本(SEO)")
    private String coverAlt;

    /** 文章内容 (Markdown或HTML) */
    @Excel(name = "文章内容 (Markdown或HTML)")
    private String content;

    /** 状态 (0=草稿, 1=已发布, 2=私密) */
    @Excel(name = "状态 (0=草稿, 1=已发布, 2=私密)")
    private String status;

    /** 是否置顶 (0=否, 1=是) */
    @Excel(name = "是否置顶 (0=否, 1=是)")
    private String isTop;

    /** 是否允许评论 (0=否, 1=是) */
    @Excel(name = "是否允许评论 (0=否, 1=是)")
    private String isCommentable;

    /** 浏览量 */
    @Excel(name = "浏览量")
    private String viewCount;

    /** 点赞量 */
    @Excel(name = "点赞量")
    private String likeCount;

    /** 发布时间 (可用于定时发布) */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "发布时间 (可用于定时发布)", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publishTime;

    /** SEO 标题 */
    @Excel(name = "SEO 标题")
    private String seoTitle;

    /** SEO 描述 */
    @Excel(name = "SEO 描述")
    private String seoDescription;

    /** SEO 关键词(逗号分隔) */
    @Excel(name = "SEO 关键词(逗号分隔)")
    private String seoKeywords;

    /** 规范化URL (Canonical) */
    @Excel(name = "规范化URL (Canonical)")
    private String canonicalUrl;

    /** 删除标志 (0=正常, 2=删除) */
    private String delFlag;

    public void setArticleId(String articleId) 
    {
        this.articleId = articleId;
    }

    public String getArticleId() 
    {
        return articleId;
    }

    public void setUserId(String userId) 
    {
        this.userId = userId;
    }

    public String getUserId() 
    {
        return userId;
    }

    public void setCategoryId(String categoryId) 
    {
        this.categoryId = categoryId;
    }

    public String getCategoryId() 
    {
        return categoryId;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setSlug(String slug) 
    {
        this.slug = slug;
    }

    public String getSlug() 
    {
        return slug;
    }

    public void setSummary(String summary) 
    {
        this.summary = summary;
    }

    public String getSummary() 
    {
        return summary;
    }

    public void setCoverImage(String coverImage) 
    {
        this.coverImage = coverImage;
    }

    public String getCoverImage() 
    {
        return coverImage;
    }

    public void setCoverAlt(String coverAlt) 
    {
        this.coverAlt = coverAlt;
    }

    public String getCoverAlt() 
    {
        return coverAlt;
    }

    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setIsTop(String isTop) 
    {
        this.isTop = isTop;
    }

    public String getIsTop() 
    {
        return isTop;
    }

    public void setIsCommentable(String isCommentable) 
    {
        this.isCommentable = isCommentable;
    }

    public String getIsCommentable() 
    {
        return isCommentable;
    }

    public void setViewCount(String viewCount) 
    {
        this.viewCount = viewCount;
    }

    public String getViewCount() 
    {
        return viewCount;
    }

    public void setLikeCount(String likeCount) 
    {
        this.likeCount = likeCount;
    }

    public String getLikeCount() 
    {
        return likeCount;
    }

    public void setPublishTime(Date publishTime) 
    {
        this.publishTime = publishTime;
    }

    public Date getPublishTime() 
    {
        return publishTime;
    }

    public void setSeoTitle(String seoTitle) 
    {
        this.seoTitle = seoTitle;
    }

    public String getSeoTitle() 
    {
        return seoTitle;
    }

    public void setSeoDescription(String seoDescription) 
    {
        this.seoDescription = seoDescription;
    }

    public String getSeoDescription() 
    {
        return seoDescription;
    }

    public void setSeoKeywords(String seoKeywords) 
    {
        this.seoKeywords = seoKeywords;
    }

    public String getSeoKeywords() 
    {
        return seoKeywords;
    }

    public void setCanonicalUrl(String canonicalUrl) 
    {
        this.canonicalUrl = canonicalUrl;
    }

    public String getCanonicalUrl() 
    {
        return canonicalUrl;
    }

    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("articleId", getArticleId())
            .append("userId", getUserId())
            .append("categoryId", getCategoryId())
            .append("title", getTitle())
            .append("slug", getSlug())
            .append("summary", getSummary())
            .append("coverImage", getCoverImage())
            .append("coverAlt", getCoverAlt())
            .append("content", getContent())
            .append("status", getStatus())
            .append("isTop", getIsTop())
            .append("isCommentable", getIsCommentable())
            .append("viewCount", getViewCount())
            .append("likeCount", getLikeCount())
            .append("publishTime", getPublishTime())
            .append("seoTitle", getSeoTitle())
            .append("seoDescription", getSeoDescription())
            .append("seoKeywords", getSeoKeywords())
            .append("canonicalUrl", getCanonicalUrl())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
