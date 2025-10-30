package com.ruoyi.blog.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 博客-分类对象 blog_category
 * 
 * @author CYX
 * @date 2025-10-31
 */
public class BlogCategory extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 分类ID */
    private String categoryId;

    /** 父分类ID（0=根） */
    @Excel(name = "父分类ID", readConverterExp = "0==根")
    private String parentId;

    /** 分类名称 */
    @Excel(name = "分类名称")
    private String name;

    /** URL别名（唯一） */
    @Excel(name = "URL别名", readConverterExp = "唯=一")
    private String slug;

    /** 显示顺序 */
    @Excel(name = "显示顺序")
    private String orderNum;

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

    public void setCategoryId(String categoryId) 
    {
        this.categoryId = categoryId;
    }

    public String getCategoryId() 
    {
        return categoryId;
    }

    public void setParentId(String parentId) 
    {
        this.parentId = parentId;
    }

    public String getParentId() 
    {
        return parentId;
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

    public void setOrderNum(String orderNum) 
    {
        this.orderNum = orderNum;
    }

    public String getOrderNum() 
    {
        return orderNum;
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
            .append("categoryId", getCategoryId())
            .append("parentId", getParentId())
            .append("name", getName())
            .append("slug", getSlug())
            .append("orderNum", getOrderNum())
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
