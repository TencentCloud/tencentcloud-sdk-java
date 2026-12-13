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
package com.tencentcloudapi.ags.v20250920.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class APIKeyInfo extends AbstractModel {

    /**
    * <p>API密钥名称</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>API密钥ID</p>
    */
    @SerializedName("KeyId")
    @Expose
    private String KeyId;

    /**
    * <p>密钥状态。可以为API_KEY_STATUS_ACTIVE，或API_KEY_STATUS_INACTIVE</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>隐藏部分字符的API密钥，方便用户辨认</p>
    */
    @SerializedName("MaskedKey")
    @Expose
    private String MaskedKey;

    /**
    * <p>API密钥创建时间</p>
    */
    @SerializedName("CreatedAt")
    @Expose
    private String CreatedAt;

    /**
    * <p>API密钥最后使用时间</p><p>参数格式：遵循RFC3339规范的UTC时间格式，例如2025-09-12T09:05:00Z</p><p>密钥从未使用过时不返回该字段；使用时间异步聚合更新，存在分钟级延迟。</p>
    */
    @SerializedName("LastUsedAt")
    @Expose
    private String LastUsedAt;

    /**
     * Get <p>API密钥名称</p> 
     * @return Name <p>API密钥名称</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>API密钥名称</p>
     * @param Name <p>API密钥名称</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>API密钥ID</p> 
     * @return KeyId <p>API密钥ID</p>
     */
    public String getKeyId() {
        return this.KeyId;
    }

    /**
     * Set <p>API密钥ID</p>
     * @param KeyId <p>API密钥ID</p>
     */
    public void setKeyId(String KeyId) {
        this.KeyId = KeyId;
    }

    /**
     * Get <p>密钥状态。可以为API_KEY_STATUS_ACTIVE，或API_KEY_STATUS_INACTIVE</p> 
     * @return Status <p>密钥状态。可以为API_KEY_STATUS_ACTIVE，或API_KEY_STATUS_INACTIVE</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>密钥状态。可以为API_KEY_STATUS_ACTIVE，或API_KEY_STATUS_INACTIVE</p>
     * @param Status <p>密钥状态。可以为API_KEY_STATUS_ACTIVE，或API_KEY_STATUS_INACTIVE</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>隐藏部分字符的API密钥，方便用户辨认</p> 
     * @return MaskedKey <p>隐藏部分字符的API密钥，方便用户辨认</p>
     */
    public String getMaskedKey() {
        return this.MaskedKey;
    }

    /**
     * Set <p>隐藏部分字符的API密钥，方便用户辨认</p>
     * @param MaskedKey <p>隐藏部分字符的API密钥，方便用户辨认</p>
     */
    public void setMaskedKey(String MaskedKey) {
        this.MaskedKey = MaskedKey;
    }

    /**
     * Get <p>API密钥创建时间</p> 
     * @return CreatedAt <p>API密钥创建时间</p>
     */
    public String getCreatedAt() {
        return this.CreatedAt;
    }

    /**
     * Set <p>API密钥创建时间</p>
     * @param CreatedAt <p>API密钥创建时间</p>
     */
    public void setCreatedAt(String CreatedAt) {
        this.CreatedAt = CreatedAt;
    }

    /**
     * Get <p>API密钥最后使用时间</p><p>参数格式：遵循RFC3339规范的UTC时间格式，例如2025-09-12T09:05:00Z</p><p>密钥从未使用过时不返回该字段；使用时间异步聚合更新，存在分钟级延迟。</p> 
     * @return LastUsedAt <p>API密钥最后使用时间</p><p>参数格式：遵循RFC3339规范的UTC时间格式，例如2025-09-12T09:05:00Z</p><p>密钥从未使用过时不返回该字段；使用时间异步聚合更新，存在分钟级延迟。</p>
     */
    public String getLastUsedAt() {
        return this.LastUsedAt;
    }

    /**
     * Set <p>API密钥最后使用时间</p><p>参数格式：遵循RFC3339规范的UTC时间格式，例如2025-09-12T09:05:00Z</p><p>密钥从未使用过时不返回该字段；使用时间异步聚合更新，存在分钟级延迟。</p>
     * @param LastUsedAt <p>API密钥最后使用时间</p><p>参数格式：遵循RFC3339规范的UTC时间格式，例如2025-09-12T09:05:00Z</p><p>密钥从未使用过时不返回该字段；使用时间异步聚合更新，存在分钟级延迟。</p>
     */
    public void setLastUsedAt(String LastUsedAt) {
        this.LastUsedAt = LastUsedAt;
    }

    public APIKeyInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public APIKeyInfo(APIKeyInfo source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.KeyId != null) {
            this.KeyId = new String(source.KeyId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.MaskedKey != null) {
            this.MaskedKey = new String(source.MaskedKey);
        }
        if (source.CreatedAt != null) {
            this.CreatedAt = new String(source.CreatedAt);
        }
        if (source.LastUsedAt != null) {
            this.LastUsedAt = new String(source.LastUsedAt);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "KeyId", this.KeyId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "MaskedKey", this.MaskedKey);
        this.setParamSimple(map, prefix + "CreatedAt", this.CreatedAt);
        this.setParamSimple(map, prefix + "LastUsedAt", this.LastUsedAt);

    }
}

