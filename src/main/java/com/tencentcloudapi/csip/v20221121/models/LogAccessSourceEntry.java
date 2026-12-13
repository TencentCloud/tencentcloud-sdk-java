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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LogAccessSourceEntry extends AbstractModel {

    /**
    * <p>日志过期时间。为空表示未过期</p><p>参数格式：YYYY-DD-MM hh:mm:ss</p>
    */
    @SerializedName("LogExpireTime")
    @Expose
    private String LogExpireTime;

    /**
     * Get <p>日志过期时间。为空表示未过期</p><p>参数格式：YYYY-DD-MM hh:mm:ss</p> 
     * @return LogExpireTime <p>日志过期时间。为空表示未过期</p><p>参数格式：YYYY-DD-MM hh:mm:ss</p>
     */
    public String getLogExpireTime() {
        return this.LogExpireTime;
    }

    /**
     * Set <p>日志过期时间。为空表示未过期</p><p>参数格式：YYYY-DD-MM hh:mm:ss</p>
     * @param LogExpireTime <p>日志过期时间。为空表示未过期</p><p>参数格式：YYYY-DD-MM hh:mm:ss</p>
     */
    public void setLogExpireTime(String LogExpireTime) {
        this.LogExpireTime = LogExpireTime;
    }

    public LogAccessSourceEntry() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogAccessSourceEntry(LogAccessSourceEntry source) {
        if (source.LogExpireTime != null) {
            this.LogExpireTime = new String(source.LogExpireTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LogExpireTime", this.LogExpireTime);

    }
}

