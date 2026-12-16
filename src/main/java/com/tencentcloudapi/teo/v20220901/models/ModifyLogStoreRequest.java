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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyLogStoreRequest extends AbstractModel {

    /**
    * <p>待修改的日志库所属站点 ID。</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>待修改的日志库 ID 。</p>
    */
    @SerializedName("LogStoreId")
    @Expose
    private String LogStoreId;

    /**
    * <p>日志库内日志留存时长，单位：天。可选值：<ul><li>31 ；</li><li>183 ；</li><li>365 。</li></ul><strong>注意</strong>：修改日志存储时长后，已有日志与新增日志将统一按照修改后存储时长淘汰，预计 24 小时左右生效。<strong>上一次修改生效前不可再次修改，请谨慎修改</strong>。</p>
    */
    @SerializedName("RetentionDays")
    @Expose
    private Long RetentionDays;

    /**
     * Get <p>待修改的日志库所属站点 ID。</p> 
     * @return ZoneId <p>待修改的日志库所属站点 ID。</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>待修改的日志库所属站点 ID。</p>
     * @param ZoneId <p>待修改的日志库所属站点 ID。</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>待修改的日志库 ID 。</p> 
     * @return LogStoreId <p>待修改的日志库 ID 。</p>
     */
    public String getLogStoreId() {
        return this.LogStoreId;
    }

    /**
     * Set <p>待修改的日志库 ID 。</p>
     * @param LogStoreId <p>待修改的日志库 ID 。</p>
     */
    public void setLogStoreId(String LogStoreId) {
        this.LogStoreId = LogStoreId;
    }

    /**
     * Get <p>日志库内日志留存时长，单位：天。可选值：<ul><li>31 ；</li><li>183 ；</li><li>365 。</li></ul><strong>注意</strong>：修改日志存储时长后，已有日志与新增日志将统一按照修改后存储时长淘汰，预计 24 小时左右生效。<strong>上一次修改生效前不可再次修改，请谨慎修改</strong>。</p> 
     * @return RetentionDays <p>日志库内日志留存时长，单位：天。可选值：<ul><li>31 ；</li><li>183 ；</li><li>365 。</li></ul><strong>注意</strong>：修改日志存储时长后，已有日志与新增日志将统一按照修改后存储时长淘汰，预计 24 小时左右生效。<strong>上一次修改生效前不可再次修改，请谨慎修改</strong>。</p>
     */
    public Long getRetentionDays() {
        return this.RetentionDays;
    }

    /**
     * Set <p>日志库内日志留存时长，单位：天。可选值：<ul><li>31 ；</li><li>183 ；</li><li>365 。</li></ul><strong>注意</strong>：修改日志存储时长后，已有日志与新增日志将统一按照修改后存储时长淘汰，预计 24 小时左右生效。<strong>上一次修改生效前不可再次修改，请谨慎修改</strong>。</p>
     * @param RetentionDays <p>日志库内日志留存时长，单位：天。可选值：<ul><li>31 ；</li><li>183 ；</li><li>365 。</li></ul><strong>注意</strong>：修改日志存储时长后，已有日志与新增日志将统一按照修改后存储时长淘汰，预计 24 小时左右生效。<strong>上一次修改生效前不可再次修改，请谨慎修改</strong>。</p>
     */
    public void setRetentionDays(Long RetentionDays) {
        this.RetentionDays = RetentionDays;
    }

    public ModifyLogStoreRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyLogStoreRequest(ModifyLogStoreRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.LogStoreId != null) {
            this.LogStoreId = new String(source.LogStoreId);
        }
        if (source.RetentionDays != null) {
            this.RetentionDays = new Long(source.RetentionDays);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "LogStoreId", this.LogStoreId);
        this.setParamSimple(map, prefix + "RetentionDays", this.RetentionDays);

    }
}

