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

public class ScheduledTaskFile extends AbstractModel {

    /**
    * <p>文件标识，与 Prompt 中占位符 [file:FileId/Name] 的 FileId 一致；仅支持 [A-Za-z0-9._-]</p>
    */
    @SerializedName("FileId")
    @Expose
    private String FileId;

    /**
    * <p>文件名，与 Prompt 中占位符 [file:FileId/Name] 的 Name 一致</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>可下载的 COS 地址（允许携带签名），仅用于一次性写入沙箱</p>
    */
    @SerializedName("CosUrl")
    @Expose
    private String CosUrl;

    /**
     * Get <p>文件标识，与 Prompt 中占位符 [file:FileId/Name] 的 FileId 一致；仅支持 [A-Za-z0-9._-]</p> 
     * @return FileId <p>文件标识，与 Prompt 中占位符 [file:FileId/Name] 的 FileId 一致；仅支持 [A-Za-z0-9._-]</p>
     */
    public String getFileId() {
        return this.FileId;
    }

    /**
     * Set <p>文件标识，与 Prompt 中占位符 [file:FileId/Name] 的 FileId 一致；仅支持 [A-Za-z0-9._-]</p>
     * @param FileId <p>文件标识，与 Prompt 中占位符 [file:FileId/Name] 的 FileId 一致；仅支持 [A-Za-z0-9._-]</p>
     */
    public void setFileId(String FileId) {
        this.FileId = FileId;
    }

    /**
     * Get <p>文件名，与 Prompt 中占位符 [file:FileId/Name] 的 Name 一致</p> 
     * @return Name <p>文件名，与 Prompt 中占位符 [file:FileId/Name] 的 Name 一致</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>文件名，与 Prompt 中占位符 [file:FileId/Name] 的 Name 一致</p>
     * @param Name <p>文件名，与 Prompt 中占位符 [file:FileId/Name] 的 Name 一致</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>可下载的 COS 地址（允许携带签名），仅用于一次性写入沙箱</p> 
     * @return CosUrl <p>可下载的 COS 地址（允许携带签名），仅用于一次性写入沙箱</p>
     */
    public String getCosUrl() {
        return this.CosUrl;
    }

    /**
     * Set <p>可下载的 COS 地址（允许携带签名），仅用于一次性写入沙箱</p>
     * @param CosUrl <p>可下载的 COS 地址（允许携带签名），仅用于一次性写入沙箱</p>
     */
    public void setCosUrl(String CosUrl) {
        this.CosUrl = CosUrl;
    }

    public ScheduledTaskFile() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ScheduledTaskFile(ScheduledTaskFile source) {
        if (source.FileId != null) {
            this.FileId = new String(source.FileId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.CosUrl != null) {
            this.CosUrl = new String(source.CosUrl);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FileId", this.FileId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "CosUrl", this.CosUrl);

    }
}

