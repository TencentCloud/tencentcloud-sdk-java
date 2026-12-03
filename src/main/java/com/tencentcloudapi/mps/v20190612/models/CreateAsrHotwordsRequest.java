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
package com.tencentcloudapi.mps.v20190612.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateAsrHotwordsRequest extends AbstractModel {

    /**
    * <p>0 临时热词 1 文件热词</p>
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * <p>热词库名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>热词库文本，Type为 0 必选</p>
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * <p>热词库文件的 base64 的内容（可携带 data URI），Type 为 1 必选</p>
    */
    @SerializedName("FileContent")
    @Expose
    private String FileContent;

    /**
    * <p>上传的文件名</p>
    */
    @SerializedName("FileName")
    @Expose
    private String FileName;

    /**
     * Get <p>0 临时热词 1 文件热词</p> 
     * @return Type <p>0 临时热词 1 文件热词</p>
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>0 临时热词 1 文件热词</p>
     * @param Type <p>0 临时热词 1 文件热词</p>
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get <p>热词库名称</p> 
     * @return Name <p>热词库名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>热词库名称</p>
     * @param Name <p>热词库名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>热词库文本，Type为 0 必选</p> 
     * @return Content <p>热词库文本，Type为 0 必选</p>
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>热词库文本，Type为 0 必选</p>
     * @param Content <p>热词库文本，Type为 0 必选</p>
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get <p>热词库文件的 base64 的内容（可携带 data URI），Type 为 1 必选</p> 
     * @return FileContent <p>热词库文件的 base64 的内容（可携带 data URI），Type 为 1 必选</p>
     */
    public String getFileContent() {
        return this.FileContent;
    }

    /**
     * Set <p>热词库文件的 base64 的内容（可携带 data URI），Type 为 1 必选</p>
     * @param FileContent <p>热词库文件的 base64 的内容（可携带 data URI），Type 为 1 必选</p>
     */
    public void setFileContent(String FileContent) {
        this.FileContent = FileContent;
    }

    /**
     * Get <p>上传的文件名</p> 
     * @return FileName <p>上传的文件名</p>
     */
    public String getFileName() {
        return this.FileName;
    }

    /**
     * Set <p>上传的文件名</p>
     * @param FileName <p>上传的文件名</p>
     */
    public void setFileName(String FileName) {
        this.FileName = FileName;
    }

    public CreateAsrHotwordsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAsrHotwordsRequest(CreateAsrHotwordsRequest source) {
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.FileContent != null) {
            this.FileContent = new String(source.FileContent);
        }
        if (source.FileName != null) {
            this.FileName = new String(source.FileName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamSimple(map, prefix + "FileContent", this.FileContent);
        this.setParamSimple(map, prefix + "FileName", this.FileName);

    }
}

