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
package com.tencentcloudapi.mna.v20210119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SetNotifyUrlRequest extends AbstractModel {

    /**
    * <p>告警通知回调url</p>
    */
    @SerializedName("NotifyUrl")
    @Expose
    private String NotifyUrl;

    /**
    * <p>告警通知回调key</p>
    */
    @SerializedName("CallbackKey")
    @Expose
    private String CallbackKey;

    /**
    * <p>流量包的告警阈值，设置阈值时则Url和Key不能为空</p><p>单位：%</p>
    */
    @SerializedName("AlarmValue")
    @Expose
    private Long AlarmValue;

    /**
     * Get <p>告警通知回调url</p> 
     * @return NotifyUrl <p>告警通知回调url</p>
     */
    public String getNotifyUrl() {
        return this.NotifyUrl;
    }

    /**
     * Set <p>告警通知回调url</p>
     * @param NotifyUrl <p>告警通知回调url</p>
     */
    public void setNotifyUrl(String NotifyUrl) {
        this.NotifyUrl = NotifyUrl;
    }

    /**
     * Get <p>告警通知回调key</p> 
     * @return CallbackKey <p>告警通知回调key</p>
     */
    public String getCallbackKey() {
        return this.CallbackKey;
    }

    /**
     * Set <p>告警通知回调key</p>
     * @param CallbackKey <p>告警通知回调key</p>
     */
    public void setCallbackKey(String CallbackKey) {
        this.CallbackKey = CallbackKey;
    }

    /**
     * Get <p>流量包的告警阈值，设置阈值时则Url和Key不能为空</p><p>单位：%</p> 
     * @return AlarmValue <p>流量包的告警阈值，设置阈值时则Url和Key不能为空</p><p>单位：%</p>
     */
    public Long getAlarmValue() {
        return this.AlarmValue;
    }

    /**
     * Set <p>流量包的告警阈值，设置阈值时则Url和Key不能为空</p><p>单位：%</p>
     * @param AlarmValue <p>流量包的告警阈值，设置阈值时则Url和Key不能为空</p><p>单位：%</p>
     */
    public void setAlarmValue(Long AlarmValue) {
        this.AlarmValue = AlarmValue;
    }

    public SetNotifyUrlRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SetNotifyUrlRequest(SetNotifyUrlRequest source) {
        if (source.NotifyUrl != null) {
            this.NotifyUrl = new String(source.NotifyUrl);
        }
        if (source.CallbackKey != null) {
            this.CallbackKey = new String(source.CallbackKey);
        }
        if (source.AlarmValue != null) {
            this.AlarmValue = new Long(source.AlarmValue);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "NotifyUrl", this.NotifyUrl);
        this.setParamSimple(map, prefix + "CallbackKey", this.CallbackKey);
        this.setParamSimple(map, prefix + "AlarmValue", this.AlarmValue);

    }
}

