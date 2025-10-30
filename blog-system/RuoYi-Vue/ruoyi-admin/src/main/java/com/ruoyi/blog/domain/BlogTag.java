package com.ruoyi.blog.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 博客-标签对象 blog_tag
 * 
 * @author ruoyi
 * @date 2025-10-31
 */
public class BlogTag extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 标签ID */
    private String tagId;

    /** 标签名称 */
    @Excel(name = "标签名称")
    private String name;

    /** URL别名（唯一） */
    @Excel(name = "URL别名", readConverterExp = "唯=一")
    private String slug;

    /** 删除标志 (0=正常, 2=删除) */
    private String delFlag;

    /** SEO 标题 */
    @Excel(name = "SEO 标题")
    private String seoTitle;

    /** SEO 描述 */
    @Excel(name = "SEO 描述")
    private String seoDescription;

    /** SEO 关键词(逗号分隔) */
    @Excel(name = "SEO 关键词(逗号分隔)")
    private String seoKeywords;

    public void setTagId(String tagId) 
    {
        this.tagId = tagId;
    }

    public String getTagId() 
    {
        return tagId;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setSlug(String slug) 
    {
        this.slug = slug;
    }

    public String getSlug() 
    {
        return slug;
    }

    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("tagId", getTagId())
            .append("name", getName())
            .append("slug", getSlug())
            .append("delFlag", getDelFlag())
            .append("seoTitle", getSeoTitle())
            .append("seoDescription", getSeoDescription())
            .append("seoKeywords", getSeoKeywords())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
