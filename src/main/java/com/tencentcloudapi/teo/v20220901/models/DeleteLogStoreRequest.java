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

public class DeleteLogStoreRequest extends AbstractModel {

    /**
    * <p>待删除的日志库所属站点 ID 。</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>待删除的日志库 ID 。</p>
    */
    @SerializedName("LogStoreId")
    @Expose
    private String LogStoreId;

    /**
     * Get <p>待删除的日志库所属站点 ID 。</p> 
     * @return ZoneId <p>待删除的日志库所属站点 ID 。</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>待删除的日志库所属站点 ID 。</p>
     * @param ZoneId <p>待删除的日志库所属站点 ID 。</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>待删除的日志库 ID 。</p> 
     * @return LogStoreId <p>待删除的日志库 ID 。</p>
     */
    public String getLogStoreId() {
        return this.LogStoreId;
    }

    /**
     * Set <p>待删除的日志库 ID 。</p>
     * @param LogStoreId <p>待删除的日志库 ID 。</p>
     */
    public void setLogStoreId(String LogStoreId) {
        this.LogStoreId = LogStoreId;
    }

    public DeleteLogStoreRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteLogStoreRequest(DeleteLogStoreRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.LogStoreId != null) {
            this.LogStoreId = new String(source.LogStoreId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "LogStoreId", this.LogStoreId);

    }
}

