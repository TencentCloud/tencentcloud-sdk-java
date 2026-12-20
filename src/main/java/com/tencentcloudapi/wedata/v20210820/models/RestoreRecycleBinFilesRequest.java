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
package com.tencentcloudapi.wedata.v20210820.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RestoreRecycleBinFilesRequest extends AbstractModel {

    /**
    * 项目id
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * 文件列表
    */
    @SerializedName("RecycleFiles")
    @Expose
    private RecycleFileReq [] RecycleFiles;

    /**
     * Get 项目id 
     * @return ProjectId 项目id
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set 项目id
     * @param ProjectId 项目id
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get 文件列表 
     * @return RecycleFiles 文件列表
     */
    public RecycleFileReq [] getRecycleFiles() {
        return this.RecycleFiles;
    }

    /**
     * Set 文件列表
     * @param RecycleFiles 文件列表
     */
    public void setRecycleFiles(RecycleFileReq [] RecycleFiles) {
        this.RecycleFiles = RecycleFiles;
    }

    public RestoreRecycleBinFilesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RestoreRecycleBinFilesRequest(RestoreRecycleBinFilesRequest source) {
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.RecycleFiles != null) {
            this.RecycleFiles = new RecycleFileReq[source.RecycleFiles.length];
            for (int i = 0; i < source.RecycleFiles.length; i++) {
                this.RecycleFiles[i] = new RecycleFileReq(source.RecycleFiles[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamArrayObj(map, prefix + "RecycleFiles.", this.RecycleFiles);

    }
}

