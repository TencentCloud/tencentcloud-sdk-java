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
package com.tencentcloudapi.tcb.v20180608.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SessionSourceInfo extends AbstractModel {

    /**
    * <p>session 来源</p><p>枚举值：</p><ul><li>HEADER： 请求头</li><li>COOKIE： 请求cookie</li><li>QUERY_STRING： 请求query</li></ul>
    */
    @SerializedName("SessionSource")
    @Expose
    private String SessionSource;

    /**
    * <p>session 名称，以字母开头，非首字母可包含数字、字母、下划线、中划线，长度5-40个字符</p>
    */
    @SerializedName("SessionName")
    @Expose
    private String SessionName;

    /**
    * <p>session 对应的路径信息</p>
    */
    @SerializedName("SessionPath")
    @Expose
    private String SessionPath;

    /**
     * Get <p>session 来源</p><p>枚举值：</p><ul><li>HEADER： 请求头</li><li>COOKIE： 请求cookie</li><li>QUERY_STRING： 请求query</li></ul> 
     * @return SessionSource <p>session 来源</p><p>枚举值：</p><ul><li>HEADER： 请求头</li><li>COOKIE： 请求cookie</li><li>QUERY_STRING： 请求query</li></ul>
     */
    public String getSessionSource() {
        return this.SessionSource;
    }

    /**
     * Set <p>session 来源</p><p>枚举值：</p><ul><li>HEADER： 请求头</li><li>COOKIE： 请求cookie</li><li>QUERY_STRING： 请求query</li></ul>
     * @param SessionSource <p>session 来源</p><p>枚举值：</p><ul><li>HEADER： 请求头</li><li>COOKIE： 请求cookie</li><li>QUERY_STRING： 请求query</li></ul>
     */
    public void setSessionSource(String SessionSource) {
        this.SessionSource = SessionSource;
    }

    /**
     * Get <p>session 名称，以字母开头，非首字母可包含数字、字母、下划线、中划线，长度5-40个字符</p> 
     * @return SessionName <p>session 名称，以字母开头，非首字母可包含数字、字母、下划线、中划线，长度5-40个字符</p>
     */
    public String getSessionName() {
        return this.SessionName;
    }

    /**
     * Set <p>session 名称，以字母开头，非首字母可包含数字、字母、下划线、中划线，长度5-40个字符</p>
     * @param SessionName <p>session 名称，以字母开头，非首字母可包含数字、字母、下划线、中划线，长度5-40个字符</p>
     */
    public void setSessionName(String SessionName) {
        this.SessionName = SessionName;
    }

    /**
     * Get <p>session 对应的路径信息</p> 
     * @return SessionPath <p>session 对应的路径信息</p>
     */
    public String getSessionPath() {
        return this.SessionPath;
    }

    /**
     * Set <p>session 对应的路径信息</p>
     * @param SessionPath <p>session 对应的路径信息</p>
     */
    public void setSessionPath(String SessionPath) {
        this.SessionPath = SessionPath;
    }

    public SessionSourceInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SessionSourceInfo(SessionSourceInfo source) {
        if (source.SessionSource != null) {
            this.SessionSource = new String(source.SessionSource);
        }
        if (source.SessionName != null) {
            this.SessionName = new String(source.SessionName);
        }
        if (source.SessionPath != null) {
            this.SessionPath = new String(source.SessionPath);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SessionSource", this.SessionSource);
        this.setParamSimple(map, prefix + "SessionName", this.SessionName);
        this.setParamSimple(map, prefix + "SessionPath", this.SessionPath);

    }
}

