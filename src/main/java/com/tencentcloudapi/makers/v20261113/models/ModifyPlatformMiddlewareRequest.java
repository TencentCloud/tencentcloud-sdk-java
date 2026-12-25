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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyPlatformMiddlewareRequest extends AbstractModel {

    /**
    * <p>工作空间ID。</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>上传的中间件文件名。</p>
    */
    @SerializedName("FileName")
    @Expose
    private String FileName;

    /**
    * <p>DescribePlatformMiddlewareToken 返回的 SourceKey。<br>调用此接口前请务必先使用上述接口查询COS临时秘钥后再将中间件内容传至平台COS桶。</p>
    */
    @SerializedName("SourceKey")
    @Expose
    private String SourceKey;

    /**
     * Get <p>工作空间ID。</p> 
     * @return ZoneId <p>工作空间ID。</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>工作空间ID。</p>
     * @param ZoneId <p>工作空间ID。</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>上传的中间件文件名。</p> 
     * @return FileName <p>上传的中间件文件名。</p>
     */
    public String getFileName() {
        return this.FileName;
    }

    /**
     * Set <p>上传的中间件文件名。</p>
     * @param FileName <p>上传的中间件文件名。</p>
     */
    public void setFileName(String FileName) {
        this.FileName = FileName;
    }

    /**
     * Get <p>DescribePlatformMiddlewareToken 返回的 SourceKey。<br>调用此接口前请务必先使用上述接口查询COS临时秘钥后再将中间件内容传至平台COS桶。</p> 
     * @return SourceKey <p>DescribePlatformMiddlewareToken 返回的 SourceKey。<br>调用此接口前请务必先使用上述接口查询COS临时秘钥后再将中间件内容传至平台COS桶。</p>
     */
    public String getSourceKey() {
        return this.SourceKey;
    }

    /**
     * Set <p>DescribePlatformMiddlewareToken 返回的 SourceKey。<br>调用此接口前请务必先使用上述接口查询COS临时秘钥后再将中间件内容传至平台COS桶。</p>
     * @param SourceKey <p>DescribePlatformMiddlewareToken 返回的 SourceKey。<br>调用此接口前请务必先使用上述接口查询COS临时秘钥后再将中间件内容传至平台COS桶。</p>
     */
    public void setSourceKey(String SourceKey) {
        this.SourceKey = SourceKey;
    }

    public ModifyPlatformMiddlewareRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyPlatformMiddlewareRequest(ModifyPlatformMiddlewareRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.FileName != null) {
            this.FileName = new String(source.FileName);
        }
        if (source.SourceKey != null) {
            this.SourceKey = new String(source.SourceKey);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "FileName", this.FileName);
        this.setParamSimple(map, prefix + "SourceKey", this.SourceKey);

    }
}

