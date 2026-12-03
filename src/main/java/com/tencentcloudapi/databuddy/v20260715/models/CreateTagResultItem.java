/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateTagResultItem extends AbstractModel {

    /**
    * 标签名称（回填请求入参 Tags[].Name）
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * 标签 ID；Result=1 时非 0，Result=2 时为 0
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * 处理结果状态码；1-成功（含同名复用），2-失败
    */
    @SerializedName("Result")
    @Expose
    private Long Result;

    /**
    * 是否本次新增；true-本次新建，false-同名已存在复用
    */
    @SerializedName("IsNewAdd")
    @Expose
    private Boolean IsNewAdd;

    /**
    * 失败错误码（Result=2 时非空）
    */
    @SerializedName("ErrorCode")
    @Expose
    private String ErrorCode;

    /**
    * 失败错误文案（Result=2 时非空）
    */
    @SerializedName("ErrorMessage")
    @Expose
    private String ErrorMessage;

    /**
    * 该标签下的标签值创建结果（顺序与请求 Tags[i].TagValues[] 对应）
    */
    @SerializedName("TagValues")
    @Expose
    private CreateTagValueResultItem [] TagValues;

    /**
     * Get 标签名称（回填请求入参 Tags[].Name） 
     * @return TagName 标签名称（回填请求入参 Tags[].Name）
     */
    public String getTagName() {
        return this.TagName;
    }

    /**
     * Set 标签名称（回填请求入参 Tags[].Name）
     * @param TagName 标签名称（回填请求入参 Tags[].Name）
     */
    public void setTagName(String TagName) {
        this.TagName = TagName;
    }

    /**
     * Get 标签 ID；Result=1 时非 0，Result=2 时为 0 
     * @return TagId 标签 ID；Result=1 时非 0，Result=2 时为 0
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set 标签 ID；Result=1 时非 0，Result=2 时为 0
     * @param TagId 标签 ID；Result=1 时非 0，Result=2 时为 0
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get 处理结果状态码；1-成功（含同名复用），2-失败 
     * @return Result 处理结果状态码；1-成功（含同名复用），2-失败
     */
    public Long getResult() {
        return this.Result;
    }

    /**
     * Set 处理结果状态码；1-成功（含同名复用），2-失败
     * @param Result 处理结果状态码；1-成功（含同名复用），2-失败
     */
    public void setResult(Long Result) {
        this.Result = Result;
    }

    /**
     * Get 是否本次新增；true-本次新建，false-同名已存在复用 
     * @return IsNewAdd 是否本次新增；true-本次新建，false-同名已存在复用
     */
    public Boolean getIsNewAdd() {
        return this.IsNewAdd;
    }

    /**
     * Set 是否本次新增；true-本次新建，false-同名已存在复用
     * @param IsNewAdd 是否本次新增；true-本次新建，false-同名已存在复用
     */
    public void setIsNewAdd(Boolean IsNewAdd) {
        this.IsNewAdd = IsNewAdd;
    }

    /**
     * Get 失败错误码（Result=2 时非空） 
     * @return ErrorCode 失败错误码（Result=2 时非空）
     */
    public String getErrorCode() {
        return this.ErrorCode;
    }

    /**
     * Set 失败错误码（Result=2 时非空）
     * @param ErrorCode 失败错误码（Result=2 时非空）
     */
    public void setErrorCode(String ErrorCode) {
        this.ErrorCode = ErrorCode;
    }

    /**
     * Get 失败错误文案（Result=2 时非空） 
     * @return ErrorMessage 失败错误文案（Result=2 时非空）
     */
    public String getErrorMessage() {
        return this.ErrorMessage;
    }

    /**
     * Set 失败错误文案（Result=2 时非空）
     * @param ErrorMessage 失败错误文案（Result=2 时非空）
     */
    public void setErrorMessage(String ErrorMessage) {
        this.ErrorMessage = ErrorMessage;
    }

    /**
     * Get 该标签下的标签值创建结果（顺序与请求 Tags[i].TagValues[] 对应） 
     * @return TagValues 该标签下的标签值创建结果（顺序与请求 Tags[i].TagValues[] 对应）
     */
    public CreateTagValueResultItem [] getTagValues() {
        return this.TagValues;
    }

    /**
     * Set 该标签下的标签值创建结果（顺序与请求 Tags[i].TagValues[] 对应）
     * @param TagValues 该标签下的标签值创建结果（顺序与请求 Tags[i].TagValues[] 对应）
     */
    public void setTagValues(CreateTagValueResultItem [] TagValues) {
        this.TagValues = TagValues;
    }

    public CreateTagResultItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTagResultItem(CreateTagResultItem source) {
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.Result != null) {
            this.Result = new Long(source.Result);
        }
        if (source.IsNewAdd != null) {
            this.IsNewAdd = new Boolean(source.IsNewAdd);
        }
        if (source.ErrorCode != null) {
            this.ErrorCode = new String(source.ErrorCode);
        }
        if (source.ErrorMessage != null) {
            this.ErrorMessage = new String(source.ErrorMessage);
        }
        if (source.TagValues != null) {
            this.TagValues = new CreateTagValueResultItem[source.TagValues.length];
            for (int i = 0; i < source.TagValues.length; i++) {
                this.TagValues[i] = new CreateTagValueResultItem(source.TagValues[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagName", this.TagName);
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "Result", this.Result);
        this.setParamSimple(map, prefix + "IsNewAdd", this.IsNewAdd);
        this.setParamSimple(map, prefix + "ErrorCode", this.ErrorCode);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);
        this.setParamArrayObj(map, prefix + "TagValues.", this.TagValues);

    }
}

