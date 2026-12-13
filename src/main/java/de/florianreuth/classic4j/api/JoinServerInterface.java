/*
 * This file is part of Classic4J - https://github.com/florianreuth/Classic4J
 * Copyright (C) 2023-2027 Florian Reuth <git@florianreuth.de>
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package de.florianreuth.classic4j.api;

import de.florianreuth.classic4j.ClassiCubeHandler;

/**
 * This interface is used to send the authentication request to the server. This is used by the {@link ClassiCubeHandler}.
 *
 * @see ClassiCubeHandler
 */
public interface JoinServerInterface {

    /**
     * Sends the authentication request to the server.
     *
     * @param serverId The server ID to use for the request.
     */
    void sendAuthRequest(final String serverId);

}
