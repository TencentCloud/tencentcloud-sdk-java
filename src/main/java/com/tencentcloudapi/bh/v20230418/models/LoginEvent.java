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
package com.tencentcloudapi.bh.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LoginEvent extends AbstractModel {

    /**
    * <p>用户名</p>
    */
    @SerializedName("UserName")
    @Expose
    private String UserName;

    /**
    * <p>姓名</p>
    */
    @SerializedName("RealName")
    @Expose
    private String RealName;

    /**
    * <p>操作时间</p>
    */
    @SerializedName("Time")
    @Expose
    private String Time;

    /**
    * <p>来源IP</p>
    */
    @SerializedName("SourceIp")
    @Expose
    private String SourceIp;

    /**
    * <p>登录入口：1-字符界面,2-图形界面，3-web页面, 4-API</p>
    */
    @SerializedName("Entry")
    @Expose
    private Long Entry;

    /**
    * <p>操作结果</p><p>枚举值：</p><ul><li>1： 成功</li><li>2： 失败</li><li>3： 失败（账号已锁定）</li></ul>
    */
    @SerializedName("Result")
    @Expose
    private Long Result;

    /**
     * Get <p>用户名</p> 
     * @return UserName <p>用户名</p>
     */
    public String getUserName() {
        return this.UserName;
    }

    /**
     * Set <p>用户名</p>
     * @param UserName <p>用户名</p>
     */
    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    /**
     * Get <p>姓名</p> 
     * @return RealName <p>姓名</p>
     */
    public String getRealName() {
        return this.RealName;
    }

    /**
     * Set <p>姓名</p>
     * @param RealName <p>姓名</p>
     */
    public void setRealName(String RealName) {
        this.RealName = RealName;
    }

    /**
     * Get <p>操作时间</p> 
     * @return Time <p>操作时间</p>
     */
    public String getTime() {
        return this.Time;
    }

    /**
     * Set <p>操作时间</p>
     * @param Time <p>操作时间</p>
     */
    public void setTime(String Time) {
        this.Time = Time;
    }

    /**
     * Get <p>来源IP</p> 
     * @return SourceIp <p>来源IP</p>
     */
    public String getSourceIp() {
        return this.SourceIp;
    }

    /**
     * Set <p>来源IP</p>
     * @param SourceIp <p>来源IP</p>
     */
    public void setSourceIp(String SourceIp) {
        this.SourceIp = SourceIp;
    }

    /**
     * Get <p>登录入口：1-字符界面,2-图形界面，3-web页面, 4-API</p> 
     * @return Entry <p>登录入口：1-字符界面,2-图形界面，3-web页面, 4-API</p>
     */
    public Long getEntry() {
        return this.Entry;
    }

    /**
     * Set <p>登录入口：1-字符界面,2-图形界面，3-web页面, 4-API</p>
     * @param Entry <p>登录入口：1-字符界面,2-图形界面，3-web页面, 4-API</p>
     */
    public void setEntry(Long Entry) {
        this.Entry = Entry;
    }

    /**
     * Get <p>操作结果</p><p>枚举值：</p><ul><li>1： 成功</li><li>2： 失败</li><li>3： 失败（账号已锁定）</li></ul> 
     * @return Result <p>操作结果</p><p>枚举值：</p><ul><li>1： 成功</li><li>2： 失败</li><li>3： 失败（账号已锁定）</li></ul>
     */
    public Long getResult() {
        return this.Result;
    }

    /**
     * Set <p>操作结果</p><p>枚举值：</p><ul><li>1： 成功</li><li>2： 失败</li><li>3： 失败（账号已锁定）</li></ul>
     * @param Result <p>操作结果</p><p>枚举值：</p><ul><li>1： 成功</li><li>2： 失败</li><li>3： 失败（账号已锁定）</li></ul>
     */
    public void setResult(Long Result) {
        this.Result = Result;
    }

    public LoginEvent() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LoginEvent(LoginEvent source) {
        if (source.UserName != null) {
            this.UserName = new String(source.UserName);
        }
        if (source.RealName != null) {
            this.RealName = new String(source.RealName);
        }
        if (source.Time != null) {
            this.Time = new String(source.Time);
        }
        if (source.SourceIp != null) {
            this.SourceIp = new String(source.SourceIp);
        }
        if (source.Entry != null) {
            this.Entry = new Long(source.Entry);
        }
        if (source.Result != null) {
            this.Result = new Long(source.Result);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "UserName", this.UserName);
        this.setParamSimple(map, prefix + "RealName", this.RealName);
        this.setParamSimple(map, prefix + "Time", this.Time);
        this.setParamSimple(map, prefix + "SourceIp", this.SourceIp);
        this.setParamSimple(map, prefix + "Entry", this.Entry);
        this.setParamSimple(map, prefix + "Result", this.Result);

    }
}

