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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PreloadFileSource extends AbstractModel {

    /**
    * <p>文件缓存 id</p>
    */
    @SerializedName("FileId")
    @Expose
    private String FileId;

    /**
    * <p>预加载文件类型</p>
    */
    @SerializedName("PreloadFileType")
    @Expose
    private String PreloadFileType;

    /**
     * Get <p>文件缓存 id</p> 
     * @return FileId <p>文件缓存 id</p>
     */
    public String getFileId() {
        return this.FileId;
    }

    /**
     * Set <p>文件缓存 id</p>
     * @param FileId <p>文件缓存 id</p>
     */
    public void setFileId(String FileId) {
        this.FileId = FileId;
    }

    /**
     * Get <p>预加载文件类型</p> 
     * @return PreloadFileType <p>预加载文件类型</p>
     */
    public String getPreloadFileType() {
        return this.PreloadFileType;
    }

    /**
     * Set <p>预加载文件类型</p>
     * @param PreloadFileType <p>预加载文件类型</p>
     */
    public void setPreloadFileType(String PreloadFileType) {
        this.PreloadFileType = PreloadFileType;
    }

    public PreloadFileSource() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PreloadFileSource(PreloadFileSource source) {
        if (source.FileId != null) {
            this.FileId = new String(source.FileId);
        }
        if (source.PreloadFileType != null) {
            this.PreloadFileType = new String(source.PreloadFileType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FileId", this.FileId);
        this.setParamSimple(map, prefix + "PreloadFileType", this.PreloadFileType);

    }
}

